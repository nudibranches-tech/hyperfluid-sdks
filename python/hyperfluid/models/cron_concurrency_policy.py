# this file is @generated
import typing as t

from ..serialization import StrEnum


class CronConcurrencyPolicy(StrEnum):
    """What a CronJob does when a run is still going at the next scheduled time."""

    ALLOW = "Allow"
    FORBID = "Forbid"
    REPLACE = "Replace"


CronConcurrencyPolicyLiteral: t.TypeAlias = t.Literal["Allow", "Forbid", "Replace"]
"""The values of :class:`CronConcurrencyPolicy`, which arguments take as plain strings too."""
