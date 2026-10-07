# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .pipeline_detail_field import PipelineDetailField


@dataclasses.dataclass(kw_only=True)
class PipelineDetailGroup(BaseModel):
    """One section of a pipeline's configuration — its connections, or one step.

    Grouped rather than flat because the flat form had to carry the structure in
    every label ("Labelize · Api key"), repeating the step name down the panel
    and leaving the reader to spot where one step ended and the next began."""

    fields: list[PipelineDetailField]

    title: str
    """The step's name, or the heading for the pipeline's connections."""

    description: str | None = None
    """What the step does, where the spec says so."""

    step_type: str | None = None
    """The executor step type this section describes, e.g.
    `hyperfluid.builtins.labelize`. Passed through rather than translated:
    naming and iconography for a step belong to the console, which owns the
    graph vocabulary the reader has just seen above. Absent for the
    connections section, and for a step whose spec omits its type."""
