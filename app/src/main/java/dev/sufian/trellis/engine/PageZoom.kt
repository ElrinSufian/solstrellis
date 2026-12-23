package dev.sufian.trellis.engine

import android.annotation.SuppressLint
import android.webkit.WebView
import androidx.webkit.ScriptHandler
import androidx.webkit.WebViewCompat
import androidx.webkit.WebViewFeature

/**
 * Sizes the whole page the way a browser's zoom setting does. The site lays out at a wider or
 * narrower width and is scaled to fit, so a smaller size shows more of it, not just smaller text.
 * Pages choose their own width through the viewport tag, so this keeps that tag set.
 */
@SuppressLint("RequiresFeature")
class PageZoom(private val webView: WebView) {

    private var handler: ScriptHandler? = null

    /** Applies to the page on screen and every page loaded after it. */
    fun set(percent: Int) {
        handler?.remove()
        handler = null
        if (percent != DEFAULT_PERCENT && WebViewFeature.isFeatureSupported(WebViewFeature.DOCUMENT_START_SCRIPT)) {
            handler = WebViewCompat.addDocumentStartJavaScript(webView, script(percent), setOf("*"))
        }
        webView.evaluateJavascript(script(percent), null)
    }

    private fun script(percent: Int) = """
        (function () {
          ${CheckPage.SCRIPT}
          if (window.top !== window || onCheckPage(window)) return;
          window.__trellisPageZoom = $percent;
          if (!window.__trellisApplyZoom) {
            window.__trellisApplyZoom = function () {
              var zoom = window.__trellisPageZoom / 100;
              var tags = document.querySelectorAll('meta[name="viewport"]');
              if (zoom === 1) {
                tags.forEach(function (tag) {
                  if (tag.dataset.trellisOriginal === undefined) return;
                  if (tag.dataset.trellisOriginal === '') { tag.remove(); return; }
                  tag.content = tag.dataset.trellisOriginal;
                  delete tag.dataset.trellisOriginal;
                });
                return;
              }
              if (!tags.length) {
                if (!document.head) return;
                var added = document.createElement('meta');
                added.name = 'viewport';
                added.dataset.trellisOriginal = '';
                document.head.appendChild(added);
                tags = [added];
              }
              var content = 'width=' + Math.round(screen.width / zoom) + ', initial-scale=' + zoom;
              tags.forEach(function (tag) {
                if (tag.dataset.trellisOriginal === undefined) tag.dataset.trellisOriginal = tag.content;
                if (tag.content !== content) tag.content = content;
              });
            };
            // Sites can rewrite the tag at any time. Once the head is there, it is all that needs watching.
            var observer = new MutationObserver(window.__trellisApplyZoom);
            var watch = { childList: true, subtree: true, attributes: true, attributeFilter: ['content'] };
            observer.observe(document, watch);
            document.addEventListener('DOMContentLoaded', function () {
              observer.disconnect();
              observer.observe(document.head, watch);
              window.__trellisApplyZoom();
            });
            window.addEventListener('orientationchange', window.__trellisApplyZoom);
          }
          window.__trellisApplyZoom();
        })();
    """.trimIndent()

    companion object {
        const val DEFAULT_PERCENT = 100
    }
}
