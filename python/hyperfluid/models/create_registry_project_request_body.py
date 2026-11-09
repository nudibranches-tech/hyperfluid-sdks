# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateRegistryProjectRequestBody(BaseModel):
    """The `CreateRegistryProjectRequestBody` object."""

    name: str
    """The `<project>` path segment in `<harbor>/<project>/<image>`."""

    description: str | None | Unset = UNSET


class _CreateRegistryProjectRequestBodyParamRequired(t.TypedDict):
    name: str
    """The `<project>` path segment in `<harbor>/<project>/<image>`."""


class CreateRegistryProjectRequestBodyParam(
    _CreateRegistryProjectRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateRegistryProjectRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
