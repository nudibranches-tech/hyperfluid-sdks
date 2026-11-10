# this file is @generated
import typing as t

from ..serialization import StrEnum


class CatalogueMode(StrEnum):
    """Whether the catalogue drives placement (ADR-0056 D8). One switch, from the
    Helm value `volumeStorage.catalogue`, read by the operator, the console
    and the cockpit."""

    OFF = "Off"
    ENFORCED = "Enforced"


CatalogueModeLiteral: t.TypeAlias = t.Literal["Off", "Enforced"]
"""The values of :class:`CatalogueMode`, which arguments take as plain strings too."""
