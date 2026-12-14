# this file is @generated
import typing as t

from ..serialization import StrEnum


class RunStage(StrEnum):
    """Where a run is, in the words the Change shows: Preparing workspace, Starting assistant, Writing
    code, then pushing what it wrote."""

    PREPARING_WORKSPACE = "preparing_workspace"
    STARTING_ASSISTANT = "starting_assistant"
    WRITING_CODE = "writing_code"
    PUSHING = "pushing"


RunStageLiteral: t.TypeAlias = t.Literal[
    "preparing_workspace", "starting_assistant", "writing_code", "pushing"
]
"""The values of :class:`RunStage`, which arguments take as plain strings too."""
