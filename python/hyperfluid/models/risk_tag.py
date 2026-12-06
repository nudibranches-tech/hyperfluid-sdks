# this file is @generated
import typing as t

from ..serialization import StrEnum


class RiskTag(StrEnum):
    """One reason a permission is risky. A permission carries zero or more; none
    means an ordinary action."""

    READS_DATA = "reads_data"
    READS_SECRETS = "reads_secrets"
    DELETES = "deletes"
    OWNER_LEVEL = "owner_level"
    BILLABLE = "billable"
    MINTS_DURABLE = "mints_durable"
    CHANGES_ACCESS = "changes_access"


RiskTagLiteral: t.TypeAlias = t.Literal[
    "reads_data",
    "reads_secrets",
    "deletes",
    "owner_level",
    "billable",
    "mints_durable",
    "changes_access",
]
"""The values of :class:`RiskTag`, which arguments take as plain strings too."""
