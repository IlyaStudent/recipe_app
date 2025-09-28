package com.org.recipeapp.core.ui.component.custom_icons


import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

object CustomIcons {

    val Utensils: ImageVector
        get() {
            if (_Utensils != null) return _Utensils!!

            _Utensils = ImageVector.Builder(
                name = "Utensils",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(3f, 2f)
                    verticalLineToRelative(7f)
                    curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                    horizontalLineToRelative(4f)
                    arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                    verticalLineTo(2f)
                    moveTo(7f, 2f)
                    verticalLineToRelative(20f)
                    moveToRelative(14f, -7f)
                    verticalLineTo(2f)
                    arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                    verticalLineToRelative(6f)
                    curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                    close()
                    moveToRelative(0f, 0f)
                    verticalLineToRelative(7f)
                }
            }.build()

            return _Utensils!!
        }

    private var _Utensils: ImageVector? = null

    val Wheat: ImageVector
        get() {
            if (_Wheat != null) return _Wheat!!

            _Wheat = ImageVector.Builder(
                name = "Wheat",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(2f, 22f)
                    lineTo(16f, 8f)
                    moveTo(3.47f, 12.53f)
                    lineTo(5f, 11f)
                    lineToRelative(1.53f, 1.53f)
                    arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 4.94f)
                    lineTo(5f, 19f)
                    lineToRelative(-1.53f, -1.53f)
                    arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -4.94f)
                    moveToRelative(4f, -4f)
                    lineTo(9f, 7f)
                    lineToRelative(1.53f, 1.53f)
                    arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 4.94f)
                    lineTo(9f, 15f)
                    lineToRelative(-1.53f, -1.53f)
                    arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -4.94f)
                    moveToRelative(4f, -4f)
                    lineTo(13f, 3f)
                    lineToRelative(1.53f, 1.53f)
                    arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 4.94f)
                    lineTo(13f, 11f)
                    lineToRelative(-1.53f, -1.53f)
                    arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, -4.94f)
                    moveTo(20f, 2f)
                    horizontalLineToRelative(2f)
                    verticalLineToRelative(2f)
                    arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                    horizontalLineToRelative(-2f)
                    verticalLineTo(6f)
                    arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(11.47f, 17.47f)
                    lineTo(13f, 19f)
                    lineToRelative(-1.53f, 1.53f)
                    arcToRelative(3.5f, 3.5f, 0f, false, true, -4.94f, 0f)
                    lineTo(5f, 19f)
                    lineToRelative(1.53f, -1.53f)
                    arcToRelative(3.5f, 3.5f, 0f, false, true, 4.94f, 0f)
                    moveToRelative(4f, -4f)
                    lineTo(17f, 15f)
                    lineToRelative(-1.53f, 1.53f)
                    arcToRelative(3.5f, 3.5f, 0f, false, true, -4.94f, 0f)
                    lineTo(9f, 15f)
                    lineToRelative(1.53f, -1.53f)
                    arcToRelative(3.5f, 3.5f, 0f, false, true, 4.94f, 0f)
                    moveToRelative(4f, -4f)
                    lineTo(21f, 11f)
                    lineToRelative(-1.53f, 1.53f)
                    arcToRelative(3.5f, 3.5f, 0f, false, true, -4.94f, 0f)
                    lineTo(13f, 11f)
                    lineToRelative(1.53f, -1.53f)
                    arcToRelative(3.5f, 3.5f, 0f, false, true, 4.94f, 0f)
                }
            }.build()

            return _Wheat!!
        }

    private var _Wheat: ImageVector? = null

    val Dessert: ImageVector
        get() {
            if (_Dessert != null) return _Dessert!!

            _Dessert = ImageVector.Builder(
                name = "Dessert",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(14f, 4f)
                    arcTo(2f, 2f, 0f, false, true, 12f, 6f)
                    arcTo(2f, 2f, 0f, false, true, 10f, 4f)
                    arcTo(2f, 2f, 0f, false, true, 14f, 4f)
                    close()
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(10.2f, 3.2f)
                    curveTo(5.5f, 4f, 2f, 8.1f, 2f, 13f)
                    arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                    verticalLineToRelative(-1f)
                    arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                    verticalLineToRelative(4f)
                    arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                    verticalLineToRelative(-4f)
                    arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                    verticalLineToRelative(1f)
                    arcToRelative(2f, 2f, 0f, false, false, 4f, 0f)
                    curveToRelative(0f, -4.9f, -3.5f, -9f, -8.2f, -9.8f)
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(3.2f, 14.8f)
                    arcToRelative(9f, 9f, 0f, false, false, 17.6f, 0f)
                }
            }.build()

            return _Dessert!!
        }

    private var _Dessert: ImageVector? = null

    val Grape: ImageVector
        get() {
            if (_Grape != null) return _Grape!!

            _Grape = ImageVector.Builder(
                name = "Grape",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(22f, 5f)
                    verticalLineTo(2f)
                    lineToRelative(-5.89f, 5.89f)
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(19.6f, 15.89f)
                    arcTo(3f, 3f, 0f, false, true, 16.6f, 18.89f)
                    arcTo(3f, 3f, 0f, false, true, 13.600000000000001f, 15.89f)
                    arcTo(3f, 3f, 0f, false, true, 19.6f, 15.89f)
                    close()
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(11.11f, 7.4f)
                    arcTo(3f, 3f, 0f, false, true, 8.11f, 10.4f)
                    arcTo(3f, 3f, 0f, false, true, 5.109999999999999f, 7.4f)
                    arcTo(3f, 3f, 0f, false, true, 11.11f, 7.4f)
                    close()
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(15.35f, 11.65f)
                    arcTo(3f, 3f, 0f, false, true, 12.35f, 14.65f)
                    arcTo(3f, 3f, 0f, false, true, 9.35f, 11.65f)
                    arcTo(3f, 3f, 0f, false, true, 15.35f, 11.65f)
                    close()
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(16.91f, 5.85f)
                    arcTo(3f, 3f, 0f, false, true, 13.91f, 8.85f)
                    arcTo(3f, 3f, 0f, false, true, 10.91f, 5.85f)
                    arcTo(3f, 3f, 0f, false, true, 16.91f, 5.85f)
                    close()
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(21.15f, 10.09f)
                    arcTo(3f, 3f, 0f, false, true, 18.15f, 13.09f)
                    arcTo(3f, 3f, 0f, false, true, 15.149999999999999f, 10.09f)
                    arcTo(3f, 3f, 0f, false, true, 21.15f, 10.09f)
                    close()
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(9.559999999999999f, 13.2f)
                    arcTo(3f, 3f, 0f, false, true, 6.56f, 16.2f)
                    arcTo(3f, 3f, 0f, false, true, 3.5599999999999996f, 13.2f)
                    arcTo(3f, 3f, 0f, false, true, 9.559999999999999f, 13.2f)
                    close()
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(13.8f, 17.44f)
                    arcTo(3f, 3f, 0f, false, true, 10.8f, 20.44f)
                    arcTo(3f, 3f, 0f, false, true, 7.800000000000001f, 17.44f)
                    arcTo(3f, 3f, 0f, false, true, 13.8f, 17.44f)
                    close()
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(8f, 19f)
                    arcTo(3f, 3f, 0f, false, true, 5f, 22f)
                    arcTo(3f, 3f, 0f, false, true, 2f, 19f)
                    arcTo(3f, 3f, 0f, false, true, 8f, 19f)
                    close()
                }
            }.build()

            return _Grape!!
        }

    private var _Grape: ImageVector? = null

    val Salad: ImageVector
        get() {
            if (_Salad != null) return _Salad!!

            _Salad = ImageVector.Builder(
                name = "Salad",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(7f, 21f)
                    horizontalLineToRelative(10f)
                    moveToRelative(-5f, 0f)
                    arcToRelative(9f, 9f, 0f, false, false, 9f, -9f)
                    horizontalLineTo(3f)
                    arcToRelative(9f, 9f, 0f, false, false, 9f, 9f)
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(11.38f, 12f)
                    arcToRelative(2.4f, 2.4f, 0f, false, true, -0.4f, -4.77f)
                    arcToRelative(2.4f, 2.4f, 0f, false, true, 3.2f, -2.77f)
                    arcToRelative(2.4f, 2.4f, 0f, false, true, 3.47f, -0.63f)
                    arcToRelative(2.4f, 2.4f, 0f, false, true, 3.37f, 3.37f)
                    arcToRelative(2.4f, 2.4f, 0f, false, true, -1.1f, 3.7f)
                    arcToRelative(2.5f, 2.5f, 0f, false, true, 0.03f, 1.1f)
                    moveTo(13f, 12f)
                    lineToRelative(4f, -4f)
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(10.9f, 7.25f)
                    arcTo(3.99f, 3.99f, 0f, false, false, 4f, 10f)
                    curveToRelative(0f, 0.73f, 0.2f, 1.41f, 0.54f, 2f)
                }
            }.build()

            return _Salad!!
        }

    private var _Salad: ImageVector? = null

    val Bean: ImageVector
        get() {
            if (_Bean != null) return _Bean!!

            _Bean = ImageVector.Builder(
                name = "Bean",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(10.165f, 6.598f)
                    curveTo(9.954f, 7.478f, 9.64f, 8.36f, 9f, 9f)
                    reflectiveCurveToRelative(-1.521f, 0.954f, -2.402f, 1.165f)
                    arcTo(6f, 6f, 0f, false, false, 8f, 22f)
                    curveToRelative(7.732f, 0f, 14f, -6.268f, 14f, -14f)
                    arcToRelative(6f, 6f, 0f, false, false, -11.835f, -1.402f)
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(5.341f, 10.62f)
                    arcToRelative(4f, 4f, 0f, true, false, 5.279f, -5.28f)
                }
            }.build()

            return _Bean!!
        }

    private var _Bean: ImageVector? = null

    val EggFried: ImageVector
        get() {
            if (_EggFried != null) return _EggFried!!

            _EggFried = ImageVector.Builder(
                name = "EggFried",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(15f, 12.5f)
                    arcTo(3.5f, 3.5f, 0f, false, true, 11.5f, 16f)
                    arcTo(3.5f, 3.5f, 0f, false, true, 8f, 12.5f)
                    arcTo(3.5f, 3.5f, 0f, false, true, 15f, 12.5f)
                    close()
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(3f, 8f)
                    curveToRelative(0f, -3.5f, 2.5f, -6f, 6.5f, -6f)
                    curveToRelative(5f, 0f, 4.83f, 3f, 7.5f, 5f)
                    reflectiveCurveToRelative(5f, 2f, 5f, 6f)
                    curveToRelative(0f, 4.5f, -2.5f, 6.5f, -7f, 6.5f)
                    curveToRelative(-2.5f, 0f, -2.5f, 2.5f, -6f, 2.5f)
                    reflectiveCurveToRelative(-7f, -2f, -7f, -5.5f)
                    curveToRelative(0f, -3f, 1.5f, -3f, 1.5f, -5f)
                    curveTo(3.5f, 10f, 3f, 9f, 3f, 8f)
                }
            }.build()

            return _EggFried!!
        }

    private var _EggFried: ImageVector? = null

    val CookingPot: ImageVector
        get() {
            if (_CookingPot != null) return _CookingPot!!

            _CookingPot = ImageVector.Builder(
                name = "CookingPot",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(2f, 12f)
                    horizontalLineToRelative(20f)
                    moveToRelative(-2f, 0f)
                    verticalLineToRelative(8f)
                    arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                    horizontalLineTo(6f)
                    arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                    verticalLineToRelative(-8f)
                    moveToRelative(0f, -4f)
                    lineToRelative(16f, -4f)
                    moveTo(8.86f, 6.78f)
                    lineToRelative(-0.45f, -1.81f)
                    arcToRelative(2f, 2f, 0f, false, true, 1.45f, -2.43f)
                    lineToRelative(1.94f, -0.48f)
                    arcToRelative(2f, 2f, 0f, false, true, 2.43f, 1.46f)
                    lineToRelative(0.45f, 1.8f)
                }
            }.build()

            return _CookingPot!!
        }

    private var _CookingPot: ImageVector? = null

    val Coffee: ImageVector
        get() {
            if (_Coffee != null) return _Coffee!!

            _Coffee = ImageVector.Builder(
                name = "Coffee",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(10f, 2f)
                    verticalLineToRelative(2f)
                    moveToRelative(4f, -2f)
                    verticalLineToRelative(2f)
                    moveToRelative(2f, 4f)
                    arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                    verticalLineToRelative(8f)
                    arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                    horizontalLineTo(7f)
                    arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                    verticalLineTo(9f)
                    arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                    horizontalLineToRelative(14f)
                    arcToRelative(4f, 4f, 0f, true, true, 0f, 8f)
                    horizontalLineToRelative(-1f)
                    moveTo(6f, 2f)
                    verticalLineToRelative(2f)
                }
            }.build()

            return _Coffee!!
        }

    private var _Coffee: ImageVector? = null

    val Soup: ImageVector
        get() {
            if (_Soup != null) return _Soup!!

            _Soup = ImageVector.Builder(
                name = "Soup",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(12f, 21f)
                    arcToRelative(9f, 9f, 0f, false, false, 9f, -9f)
                    horizontalLineTo(3f)
                    arcToRelative(9f, 9f, 0f, false, false, 9f, 9f)
                    moveToRelative(-5f, 0f)
                    horizontalLineToRelative(10f)
                    moveToRelative(2.5f, -9f)
                    lineTo(22f, 6f)
                    moveToRelative(-5.75f, -3f)
                    curveToRelative(0.27f, 0.1f, 0.8f, 0.53f, 0.75f, 1.36f)
                    curveToRelative(-0.06f, 0.83f, -0.93f, 1.2f, -1f, 2.02f)
                    curveToRelative(-0.05f, 0.78f, 0.34f, 1.24f, 0.73f, 1.62f)
                    moveToRelative(-5.48f, -5f)
                    curveToRelative(0.27f, 0.1f, 0.8f, 0.53f, 0.74f, 1.36f)
                    curveToRelative(-0.05f, 0.83f, -0.93f, 1.2f, -0.98f, 2.02f)
                    curveToRelative(-0.06f, 0.78f, 0.33f, 1.24f, 0.72f, 1.62f)
                    moveTo(6.25f, 3f)
                    curveToRelative(0.27f, 0.1f, 0.8f, 0.53f, 0.75f, 1.36f)
                    curveToRelative(-0.06f, 0.83f, -0.93f, 1.2f, -1f, 2.02f)
                    curveToRelative(-0.05f, 0.78f, 0.34f, 1.24f, 0.74f, 1.62f)
                }
            }.build()

            return _Soup!!
        }

    private var _Soup: ImageVector? = null

    val ChefHat: ImageVector
        get() {
            if (_ChefHat != null) return _ChefHat!!

            _ChefHat = ImageVector.Builder(
                name = "ChefHat",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(17f, 21f)
                    arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                    verticalLineToRelative(-5.35f)
                    curveToRelative(0f, -0.457f, 0.316f, -0.844f, 0.727f, -1.041f)
                    arcToRelative(4f, 4f, 0f, false, false, -2.134f, -7.589f)
                    arcToRelative(5f, 5f, 0f, false, false, -9.186f, 0f)
                    arcToRelative(4f, 4f, 0f, false, false, -2.134f, 7.588f)
                    curveToRelative(0.411f, 0.198f, 0.727f, 0.585f, 0.727f, 1.041f)
                    verticalLineTo(20f)
                    arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                    close()
                    moveTo(6f, 17f)
                    horizontalLineToRelative(12f)
                }
            }.build()

            return _ChefHat!!
        }

    private var _ChefHat: ImageVector? = null

    val Sandwich: ImageVector
        get() {
            if (_Sandwich != null) return _Sandwich!!

            _Sandwich = ImageVector.Builder(
                name = "Sandwich",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(3f, 11f)
                    verticalLineToRelative(3f)
                    arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                    horizontalLineToRelative(16f)
                    arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                    verticalLineToRelative(-3f)
                    moveToRelative(-9f, 8f)
                    horizontalLineTo(4f)
                    arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                    verticalLineToRelative(-2f)
                    arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                    horizontalLineToRelative(16f)
                    arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                    verticalLineToRelative(2f)
                    arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                    horizontalLineToRelative(-3.83f)
                    moveTo(3f, 11f)
                    lineToRelative(7.77f, -6.04f)
                    arcToRelative(2f, 2f, 0f, false, true, 2.46f, 0f)
                    lineTo(21f, 11f)
                    close()
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(12.97f, 19.77f)
                    lineTo(7f, 15f)
                    horizontalLineToRelative(12.5f)
                    lineToRelative(-3.75f, 4.5f)
                    arcToRelative(2f, 2f, 0f, false, true, -2.78f, 0.27f)
                }
            }.build()

            return _Sandwich!!
        }

    private var _Sandwich: ImageVector? = null

    val Pizza: ImageVector
        get() {
            if (_Pizza != null) return _Pizza!!

            _Pizza = ImageVector.Builder(
                name = "Pizza",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(15f, 11f)
                    horizontalLineToRelative(0.01f)
                    moveTo(11f, 15f)
                    horizontalLineToRelative(0.01f)
                    moveTo(16f, 16f)
                    horizontalLineToRelative(0.01f)
                    moveTo(2f, 16f)
                    lineToRelative(20f, 6f)
                    lineToRelative(-6f, -20f)
                    arcTo(20f, 20f, 0f, false, false, 2f, 16f)
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(5.71f, 17.11f)
                    arcToRelative(17.04f, 17.04f, 0f, false, true, 11.4f, -11.4f)
                }
            }.build()

            return _Pizza!!
        }

    private var _Pizza: ImageVector? = null

    val GlassWater: ImageVector
        get() {
            if (_GlassWater != null) return _GlassWater!!

            _GlassWater = ImageVector.Builder(
                name = "GlassWater",
                defaultWidth = 24.dp,
                defaultHeight = 24.dp,
                viewportWidth = 24f,
                viewportHeight = 24f
            ).apply {
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(15.2f, 22f)
                    horizontalLineTo(8.8f)
                    arcToRelative(2f, 2f, 0f, false, true, -2f, -1.79f)
                    lineTo(5f, 3f)
                    horizontalLineToRelative(14f)
                    lineToRelative(-1.81f, 17.21f)
                    arcTo(2f, 2f, 0f, false, true, 15.2f, 22f)
                }
                path(
                    stroke = SolidColor(Color.Black),
                    strokeLineWidth = 2f,
                    strokeLineCap = StrokeCap.Round,
                    strokeLineJoin = StrokeJoin.Round
                ) {
                    moveTo(6f, 12f)
                    arcToRelative(5f, 5f, 0f, false, true, 6f, 0f)
                    arcToRelative(5f, 5f, 0f, false, false, 6f, 0f)
                }
            }.build()

            return _GlassWater!!
        }

    private var _GlassWater: ImageVector? = null





}