# this file is @generated
import typing as t

from ..serialization import StrEnum


class ClassSource(StrEnum):
    """Whose rule gives the organization its class on a model."""

    POLICY = "policy"
    DEFAULT = "default"


ClassSourceLiteral: t.TypeAlias = t.Literal["policy", "default"]
"""The values of :class:`ClassSource`, which arguments take as plain strings too."""
