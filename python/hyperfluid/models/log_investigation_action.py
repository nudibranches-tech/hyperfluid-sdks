# this file is @generated
import typing as t

from ..serialization import StrEnum


class LogInvestigationAction(StrEnum):
    """What happened to the run."""

    CREATED = "created"
    STOPPED = "stopped"
    FINISHED = "finished"
    DELETED = "deleted"
    PURGED = "purged"
    MODEL_CALL = "model_call"


LogInvestigationActionLiteral: t.TypeAlias = t.Literal[
    "created", "stopped", "finished", "deleted", "purged", "model_call"
]
"""The values of :class:`LogInvestigationAction`, which arguments take as plain strings too."""
