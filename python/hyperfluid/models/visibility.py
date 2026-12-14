# this file is @generated
import typing as t

from ..serialization import StrEnum


class Visibility(StrEnum):
    """Who may use an Interface (ADR-0060 D5, invariant I2)."""

    PRODUCT = "product"
    GROUP = "group"
    ORG = "org"


VisibilityLiteral: t.TypeAlias = t.Literal["product", "group", "org"]
"""The values of :class:`Visibility`, which arguments take as plain strings too."""
