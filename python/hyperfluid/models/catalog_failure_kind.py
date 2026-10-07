# this file is @generated
import typing as t

from ..serialization import StrEnum


class CatalogFailureKind(StrEnum):
    """What class of failure hit a catalog.

    Carried separately from the message so the console can enrich the ones it
    has something to say about (a trust failure earns the Data Dock's attached
    CA bundles) without parsing engine text back out of a string, and so the UI
    can tell "this connector is misconfigured" from "this connector is slow"."""

    CERTIFICATE_TRUST = "certificate_trust"
    TIMEOUT = "timeout"
    OTHER = "other"


CatalogFailureKindLiteral: t.TypeAlias = t.Literal[
    "certificate_trust", "timeout", "other"
]
"""The values of :class:`CatalogFailureKind`, which arguments take as plain strings too."""
