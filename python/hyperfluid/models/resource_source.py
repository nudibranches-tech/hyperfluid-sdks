# this file is @generated
import typing as t

from ..serialization import StrEnum


class ResourceSource(StrEnum):
    """Whether a schema / table was declared via a Hyperfluid CRD
    (`TrinoSchema`, `TrinoTable`) or materialized ad-hoc through Trino DDL.

    Lives here (domain layer) rather than in the HTTP DTO layer because
    both domain models and HTTP responses carry this label."""

    CRD = "crd"
    ADHOC = "adhoc"


ResourceSourceLiteral: t.TypeAlias = t.Literal["crd", "adhoc"]
"""The values of :class:`ResourceSource`, which arguments take as plain strings too."""
