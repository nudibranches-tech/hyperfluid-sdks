# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import UNSET, BaseModel, Unset


@dataclasses.dataclass(kw_only=True)
class CreateRegistryProjectRequestBody(BaseModel):
    """The `CreateRegistryProjectRequestBody` object."""

    name: str
    """The `<project>` path segment in `<harbor>/<project>/<image>`."""

    description: str | None | Unset = UNSET
