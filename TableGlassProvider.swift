import UIKit

class TableGlassProvider {
    func getCoords(for view: UIView) -> CGRect {
        var frames: [CGRect] = []
        collectElements(root: view, current: view, frames: &frames)

        guard !frames.isEmpty else { return .zero }

        let minX = frames.map { $0.minX }.min()!
        let minY = frames.map { $0.minY }.min()!
        let maxX = frames.map { $0.maxX }.max()!
        let maxY = frames.map { $0.maxY }.max()!

        return CGRect(x: minX, y: minY, width: maxX - minX, height: maxY - minY)
    }

    private func isWhite(_ view: UIView) -> Bool {
        guard let color = view.backgroundColor else { return false }
        var r: CGFloat = 0, g: CGFloat = 0, b: CGFloat = 0, a: CGFloat = 0
        color.getRed(&r, green: &g, blue: &b, alpha: &a)
        return r >= 250/255 && g >= 250/255 && b >= 250/255
    }

    private func collectElements(root: UIView, current: UIView, frames: inout [CGRect]) {
        if !isWhite(current) {
            let frame = current.convert(current.bounds, to: root)
            frames.append(frame)
            return
        }
        for subview in current.subviews {
            collectElements(root: root, current: subview, frames: &frames)
        }
    }
}
