# this file is @generated
import typing as t

from ..serialization import StrEnum


class StyleToken(StrEnum):
    """The Yggdrasil UI design tokens a catalog Style may set. Declaration order is the order of
    `tokens.css`. `--ygg-focus` and `--ygg-shadow` are not editable in S1."""

    SURFACE = "surface"
    SURFACE_MUTED = "surface-muted"
    BORDER = "border"
    TEXT = "text"
    TEXT_MUTED = "text-muted"
    ACCENT = "accent"
    ACCENT_STRONG = "accent-strong"
    ON_ACCENT = "on-accent"
    SUCCESS = "success"
    SUCCESS_SURFACE = "success-surface"
    WARNING = "warning"
    WARNING_SURFACE = "warning-surface"
    DANGER = "danger"
    DANGER_SURFACE = "danger-surface"
    INFO = "info"
    INFO_SURFACE = "info-surface"


StyleTokenLiteral: t.TypeAlias = t.Literal[
    "surface",
    "surface-muted",
    "border",
    "text",
    "text-muted",
    "accent",
    "accent-strong",
    "on-accent",
    "success",
    "success-surface",
    "warning",
    "warning-surface",
    "danger",
    "danger-surface",
    "info",
    "info-surface",
]
"""The values of :class:`StyleToken`, which arguments take as plain strings too."""
