# this file is @generated
import typing as t

from ..serialization import StrEnum


class ExposureMode(StrEnum):
    """How a Trino catalog is surfaced through Bifrost and the unified catalog.

    No `catalog_exposures` row for a catalog is equivalent to [`ExposureMode::All`]
    — the historical "everything is visible" behavior — so only catalogs that
    opt into curation pay the lookup."""

    ALL = "all"
    SELECTED = "selected"


ExposureModeLiteral: t.TypeAlias = t.Literal["all", "selected"]
"""The values of :class:`ExposureMode`, which arguments take as plain strings too."""
