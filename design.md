---
version: alpha
name: ChatGPT-Mobile-App-Design
description: "Native mobile app design system based on ChatGPT's monochrome visual language, system typography, pill-shaped controls, adaptive layouts, and platform-native interactions."
status: Draft
platformsCovered:
  - Android
  - iOS
reviewer: ""
verifiedAt: ""

colors:
  primary: "#0d0d0d"
  on-primary: "#ffffff"
  canvas: "#fcfcfc"
  surface: "#ffffff"
  secondary: "#f3f3f3"
  ink: "#0d0d0d"
  ink-secondary: "#5d5d5d"
  border: "#e8e8e8"
  info: "#0285ff"
  success: "#00a240"
  danger: "#e02e2a"
  warning: "#e25507"
  dark-canvas: "#000000"
  dark-surface: "#212121"
  dark-ink: "#ffffff"
  dark-ink-secondary: "#cdcdcd"
  dark-control: "#414141"

typography:
  display:
    fontFamily: "System"
    fontSize: 32sp
    fontWeight: 500
    lineHeight: 40sp
    letterSpacing: -0.8sp
  headline:
    fontFamily: "System"
    fontSize: 24sp
    fontWeight: 400
    lineHeight: 32sp
  title:
    fontFamily: "System"
    fontSize: 20sp
    fontWeight: 600
    lineHeight: 28sp
  body:
    fontFamily: "System"
    fontSize: 16sp
    fontWeight: 400
    lineHeight: 24sp
  body-small:
    fontFamily: "System"
    fontSize: 14sp
    fontWeight: 400
    lineHeight: 20sp
  button:
    fontFamily: "System"
    fontSize: 14sp
    fontWeight: 600
    lineHeight: 20sp
  caption:
    fontFamily: "System"
    fontSize: 12sp
    fontWeight: 400
    lineHeight: 16sp

rounded:
  radius-xs: 4dp
  radius-sm: 6dp
  radius-md: 8dp
  radius-lg: 10dp
  radius-xl: 12dp
  radius-2xl: 16dp
  radius-3xl: 20dp
  radius-4xl: 24dp
  full: 9999dp

spacing:
  xs: 4dp
  sm: 8dp
  md: 12dp
  lg: 16dp
  xl: 20dp
  2xl: 24dp
  3xl: 32dp
  4xl: 40dp
  5xl: 48dp

controls:
  minimum-touch-target-android: 48dp
  minimum-touch-target-ios: 44pt
  button-height: 44dp
  input-height: 48dp
  icon-button-size: 48dp
  bottom-navigation-height: 64dp
  toolbar-height: 56dp

components:
  button-primary:
    backgroundColor: "{colors.primary}"
    textColor: "{colors.on-primary}"
    typography: "{typography.button}"
    rounded: "{rounded.full}"
    height: 48dp
    padding: 0 20dp

  button-secondary:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.ink}"
    typography: "{typography.button}"
    rounded: "{rounded.full}"
    height: 48dp
    padding: 0 20dp
    border: "1dp solid {colors.border}"

  button-soft:
    backgroundColor: "{colors.secondary}"
    textColor: "{colors.ink}"
    typography: "{typography.button}"
    rounded: "{rounded.full}"
    height: 44dp
    padding: 0 16dp

  icon-button:
    backgroundColor: transparent
    textColor: "{colors.ink}"
    rounded: "{rounded.full}"
    size: 48dp

  input:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.ink}"
    border: "1dp solid {colors.border}"
    rounded: "{rounded.xl}"
    height: 48dp
    padding: 0 16dp

  card:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.ink}"
    rounded: "{rounded.2xl}"
    padding: 16dp
    border: "1dp solid {colors.border}"

  bottom-navigation:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.ink}"
    height: 64dp

  toolbar:
    backgroundColor: "{colors.canvas}"
    textColor: "{colors.ink}"
    height: 56dp

  divider:
    color: "{colors.border}"
    height: 1dp

  chip:
    backgroundColor: "{colors.secondary}"
    textColor: "{colors.ink}"
    rounded: "{rounded.full}"
    height: 36dp
    padding: 0 12dp

  dialog:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.ink}"
    rounded: "{rounded.2xl}"
    padding: 24dp

  bottom-sheet:
    backgroundColor: "{colors.surface}"
    textColor: "{colors.ink}"
    rounded: "{rounded.2xl}"
    padding: 20dp

  snackbar:
    backgroundColor: "{colors.dark-surface}"
    textColor: "{colors.dark-ink}"
    rounded: "{rounded.lg}"
    padding: 16dp
---

# ChatGPT Mobile App Design System

## Overview

A minimalist mobile interface based on ChatGPT's visual language.

Core design principles:

1. Monochrome-first interface.
2. Native system typography.
3. Rounded pill-shaped buttons.
4. Clean cards and subtle borders.
5. Consistent light and dark themes.
6. Platform-native navigation and interactions.
7. Minimal visual clutter and clear hierarchy.

## Platform: Android

### Navigation
- Native Android navigation patterns.
- Top app bar with back navigation.
- Bottom navigation for primary destinations.
- Navigation rail for tablet layouts.
- System back gesture support.
- Preserve Android edge-to-edge layout.

### Layout
- Responsive layouts for phones and tablets.
- 16dp standard horizontal screen padding.
- 8dp spacing grid.
- Scrollable content areas.
- Respect status bar and navigation bar insets.
- Support portrait and landscape orientations.

### Components
- Material-compatible buttons and inputs.
- Rounded cards and containers.
- Native switches and selection controls.
- Bottom sheets for contextual actions.
- Dialogs for important confirmations.
- Snackbars for temporary feedback.

### Typography
- Use Android system sans-serif.
- Support Android font scaling.
- Maintain readable text hierarchy.
- Avoid fixed-height text containers.

### Touch interactions
- Minimum 48dp touch target.
- Ripple feedback on interactive elements.
- Clear pressed, focused, disabled and selected states.
- Support accessibility services.

## Platform: iOS

### Navigation
- Native navigation controller patterns.
- Navigation bar with back button.
- Native bottom tab bar.
- Swipe-from-edge back navigation.
- Native modal presentation.

### Layout
- Respect safe areas.
- Support Dynamic Type.
- Adapt to all iPhone and iPad sizes.
- Maintain consistent spacing.
- Support portrait and landscape layouts.

### Components
- Native Cupertino-compatible controls.
- Rounded pill buttons.
- Native action sheets.
- Modal sheets and alerts.
- Segmented controls and switches.

### Typography
- Use SF Pro system font.
- Support Dynamic Type.
- Maintain readable line lengths.
- Avoid fixed-height text containers.

### Touch interactions
- Minimum 44pt touch target.
- Native gesture interactions.
- Haptic feedback for meaningful actions.
- Clear pressed and disabled states.

## Color System

### Light Theme
- Canvas: #fcfcfc
- Surface: #ffffff
- Primary: #0d0d0d
- Secondary: #f3f3f3
- Text: #0d0d0d
- Secondary text: #5d5d5d
- Border: #e8e8e8

### Dark Theme
- Canvas: #000000
- Surface: #212121
- Primary: #ffffff
- Secondary: #414141
- Text: #ffffff
- Secondary text: #cdcdcd

### Semantic Colors
- Information: #0285ff
- Success: #00a240
- Danger: #e02e2a
- Warning: #e25507

Use semantic colors only when communicating status, feedback or important state.

## Iconography and Motion

- Prefer native platform icons.
- Android: Material Symbols.
- iOS: SF Symbols.
- Consistent 20dp–24dp icon sizing.
- Avoid mixing unrelated icon styles.
- Use subtle transitions.
- Prefer 150–250ms animations.
- Respect reduced-motion accessibility settings.

## Accessibility

- Support screen readers.
- Provide meaningful accessibility labels.
- Maintain sufficient color contrast.
- Support system font scaling.
- Never communicate status using color alone.
- Provide visible focus indicators.
- Support keyboard navigation where applicable.

## Cross-Platform Consistency

Keep these elements consistent:
- Color palette.
- Typography hierarchy.
- Border and radius system.
- Button appearance.
- Card styling.
- Spacing system.
- Light and dark themes.

Allow platform-specific differences in:
- Navigation.
- System controls.
- Dialog presentation.
- Gestures.
- Haptic feedback.
- Safe areas and system bars.

## Do's

- Maintain a clean monochrome interface.
- Use consistent spacing and rounded surfaces.
- Follow native platform conventions.
- Prioritize readability.
- Use system fonts.
- Support light and dark modes.
- Keep interactions predictable.

## Don'ts

- Do not introduce unnecessary brand colors.
- Do not use excessive shadows.
- Do not mix multiple typography families.
- Do not create web-style navigation in native apps.
- Do not use inconsistent corner radii.
- Do not use tiny touch targets.
- Do not overload screens with unnecessary elements.

## Implementation in TimeBill (Android)

- Tokens: `res/values/colors.xml` (light) and `res/values-night/colors.xml` (dark), plus `res/values/dimens.xml` for spacing, radii and control sizes. Dark border uses `#303030`.
- Theme: `res/values/themes.xml` maps the tokens onto Material 3 (`Theme.TimeBill`), so every screen follows light/dark automatically.
- Components: `res/values/styles.xml` holds `Widget.TimeBill.Button` (primary pill), `.Secondary`, `.Soft`, `.Text`, `.Danger`, `Widget.TimeBill.Card` (16dp, 1dp border, no shadow), `Widget.TimeBill.TextInput` (12dp), toolbar, FAB, bottom navigation, chip, switch, snackbar, dialog and bottom sheet styles.
- Legacy color names (`accent_gold`, `header_text`, ...) remain as aliases of the new tokens for compatibility.
