# this file is @generated
import typing as t

from ..serialization import StrEnum


class FixTarget(StrEnum):
    """A closed list of screens a fix can point at; a fix never carries a command."""

    APP_ENVIRONMENT = "app_environment"
    APP_WORKLOAD = "app_workload"
    APP_DEPLOYS = "app_deploys"
    DATABASE_OVERVIEW = "database_overview"
    DATABASE_METRICS = "database_metrics"


FixTargetLiteral: t.TypeAlias = t.Literal[
    "app_environment",
    "app_workload",
    "app_deploys",
    "database_overview",
    "database_metrics",
]
"""The values of :class:`FixTarget`, which arguments take as plain strings too."""
