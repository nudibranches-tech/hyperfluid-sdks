# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class LaunchNextflowRunRequestBody(BaseModel):
    """The `LaunchNextflowRunRequestBody` object."""

    pipeline: str
    """A hosted-project shorthand (`nf-core/rnaseq`) or an `https://`
    repository URL."""

    cleanup: bool | None | Unset = UNSET
    """Delete intermediate work files when the run succeeds."""

    name: str | None | Unset = UNSET
    """The run's name (also the `NextflowRun` CR name). When omitted, one is
    generated from the pipeline's repository slug plus a short random
    suffix."""

    params: str | None | Unset = UNSET
    """Pipeline parameters as a JSON object, passed with `-params-file`."""

    profiles: list[str] | None = None
    """Config profiles (`-profile`)."""

    resume_from: str | None | Unset = UNSET
    """A finished run of the same environment to resume (`-resume`). Must
    name a run in a terminal phase with a session id."""

    revision: str | None | Unset = UNSET
    """Branch, tag or commit (`-r`). Omitted runs the default branch."""

    timeout_minutes: int | None | Unset = UNSET
    """Wall-clock ceiling of the head, in minutes. Omitted resolves to the
    platform default."""


class _LaunchNextflowRunRequestBodyParamRequired(t.TypedDict):
    pipeline: str
    """A hosted-project shorthand (`nf-core/rnaseq`) or an `https://`
    repository URL."""


class LaunchNextflowRunRequestBodyParam(
    _LaunchNextflowRunRequestBodyParamRequired, total=False
):
    """The JSON of :class:`LaunchNextflowRunRequestBody` as a dict, keyed by its JSON names: methods take either."""

    cleanup: bool | None
    """Delete intermediate work files when the run succeeds."""

    name: str | None
    """The run's name (also the `NextflowRun` CR name). When omitted, one is
    generated from the pipeline's repository slug plus a short random
    suffix."""

    params: str | None
    """Pipeline parameters as a JSON object, passed with `-params-file`."""

    profiles: list[str]
    """Config profiles (`-profile`)."""

    resume_from: str | None
    """A finished run of the same environment to resume (`-resume`). Must
    name a run in a terminal phase with a session id."""

    revision: str | None
    """Branch, tag or commit (`-r`). Omitted runs the default branch."""

    timeout_minutes: int | None
    """Wall-clock ceiling of the head, in minutes. Omitted resolves to the
    platform default."""
