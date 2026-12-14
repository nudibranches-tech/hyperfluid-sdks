# this file is @generated
import typing as t

from ..serialization import StrEnum


class UpgradeTarget(StrEnum):
    """What "Preview upgrade" upgrades."""

    UI = "ui"
    TEMPLATE = "template"


UpgradeTargetLiteral: t.TypeAlias = t.Literal["ui", "template"]
"""The values of :class:`UpgradeTarget`, which arguments take as plain strings too."""
