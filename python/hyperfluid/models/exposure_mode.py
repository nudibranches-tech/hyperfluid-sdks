# this file is @generated
import typing as t

from ..serialization import StrEnum


class ExposureMode(StrEnum):
    """How a Trino catalog is surfaced through Bifrost and the unified catalog."""

    ALL = "all"
    SELECTED = "selected"


ExposureModeLiteral: t.TypeAlias = t.Literal["all", "selected"]
"""The values of :class:`ExposureMode`, which arguments take as plain strings too."""
