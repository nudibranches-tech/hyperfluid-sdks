# this file is @generated
import typing as t

from ..serialization import StrEnum


class PipelineEditLimit(StrEnum):
    """Why a pipeline can only be rescheduled."""

    FILE_ROUTER = "file_router"
    IMPORT_API_COPY = "import_api_copy"
    UNRECOGNIZED_DEFINITION = "unrecognized_definition"


PipelineEditLimitLiteral: t.TypeAlias = t.Literal[
    "file_router", "import_api_copy", "unrecognized_definition"
]
"""The values of :class:`PipelineEditLimit`, which arguments take as plain strings too."""
