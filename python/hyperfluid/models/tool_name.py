# this file is @generated
import typing as t

from ..serialization import StrEnum


class ToolName(StrEnum):
    """The closed tool set. The two terminal tools end a turn."""

    SEARCH_LOGS = "search_logs"
    GET_METRICS = "get_metrics"
    GET_APP_STATUS = "get_app_status"
    LIST_DEPLOYS = "list_deploys"
    GET_DATABASE_STATUS = "get_database_status"
    MAP_ENVIRONMENT = "map_environment"
    SUBMIT_FINDINGS = "submit_findings"
    SUBMIT_INCONCLUSIVE = "submit_inconclusive"


ToolNameLiteral: t.TypeAlias = t.Literal[
    "search_logs",
    "get_metrics",
    "get_app_status",
    "list_deploys",
    "get_database_status",
    "map_environment",
    "submit_findings",
    "submit_inconclusive",
]
"""The values of :class:`ToolName`, which arguments take as plain strings too."""
