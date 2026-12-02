# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t
from uuid import UUID

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .helm_conversion_engine import (
        HelmConversionEngine,
        HelmConversionEngineLiteral,
    )


@dataclasses.dataclass(kw_only=True)
class StartHelmConversionRunRequest(BaseModel):
    """`POST /runs`. `model` is not on it: the environment's settings choose it."""

    chart_path: str
    """The chart's directory, repository-relative; `.` is the root."""

    engine: HelmConversionEngine | HelmConversionEngineLiteral

    repository_id: UUID

    ref: str | None | Unset = UNSET
    """What is converted, never what is pushed. Absent: the repository's
    default ref."""

    values_file: str | None | Unset = UNSET
    """A values file, relative to the repository root."""


class _StartHelmConversionRunRequestParamRequired(t.TypedDict):
    chart_path: str
    """The chart's directory, repository-relative; `.` is the root."""

    engine: HelmConversionEngine | HelmConversionEngineLiteral

    repository_id: UUID


class StartHelmConversionRunRequestParam(
    _StartHelmConversionRunRequestParamRequired, total=False
):
    """The JSON of :class:`StartHelmConversionRunRequest` as a dict, keyed by its JSON names: methods take either."""

    ref: str | None
    """What is converted, never what is pushed. Absent: the repository's
    default ref."""

    values_file: str | None
    """A values file, relative to the repository root."""
