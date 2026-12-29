# this file is @generated
import typing as t

from ..serialization import StrEnum


class ResourceSource(StrEnum):
    """Whether a schema or a table is declared on the platform (`Crd`) or was created directly in Trino
    (`Adhoc`)."""

    CRD = "crd"
    ADHOC = "adhoc"


ResourceSourceLiteral: t.TypeAlias = t.Literal["crd", "adhoc"]
"""The values of :class:`ResourceSource`, which arguments take as plain strings too."""
