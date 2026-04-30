import android.graphics.Rect
import android.graphics.drawable.ColorDrawable
import android.view.View
import android.view.ViewGroup

class TableGlassProvider {
    fun getCoords(view: View): Rect {
        val elements = mutableListOf<Rect>()
        collectElements(root = view, view = view, result = elements)

        if (elements.isEmpty()) return Rect(0, 0, 0, 0)

        var minLeft = Int.MAX_VALUE
        var minTop = Int.MAX_VALUE
        var maxRight = Int.MIN_VALUE
        var maxBottom = Int.MIN_VALUE

        for (r in elements) {
            if (r.left < minLeft) minLeft = r.left
            if (r.top < minTop) minTop = r.top
            if (r.right > maxRight) maxRight = r.right
            if (r.bottom > maxBottom) maxBottom = r.bottom
        }

        return Rect(minLeft, minTop, maxRight, maxBottom)
    }

    private fun isWhite(view: View): Boolean {
        val bg = view.background
        if (bg is ColorDrawable) {
            val c = bg.color
            val r = (c shr 16) and 0xFF
            val g = (c shr 8) and 0xFF
            val b = c and 0xFF
            return r >= 250 && g >= 250 && b >= 250
        }
        return false
    }

    private fun collectElements(root: View, view: View, result: MutableList<Rect>) {
        if (!isWhite(view)) {
            val rootLoc = IntArray(2)
            val viewLoc = IntArray(2)
            root.getLocationOnScreen(rootLoc)
            view.getLocationOnScreen(viewLoc)
            val left = viewLoc[0] - rootLoc[0]
            val top = viewLoc[1] - rootLoc[1]
            result.add(Rect(left, top, left + view.width, top + view.height))
            return
        }
        if (view is ViewGroup) {
            for (i in 0 until view.childCount) {
                collectElements(root, view.getChildAt(i), result)
            }
        }
    }
}
