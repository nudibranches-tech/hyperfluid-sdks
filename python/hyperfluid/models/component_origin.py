# this file is @generated
import typing as t

from ..serialization import StrEnum


class ComponentOrigin(StrEnum):
    """Where a component comes from: the design system, or the product's own code."""

    STANDARD = "standard"
    CUSTOM = "custom"


ComponentOriginLiteral: t.TypeAlias = t.Literal["standard", "custom"]
"""The values of :class:`ComponentOrigin`, which arguments take as plain strings too."""
