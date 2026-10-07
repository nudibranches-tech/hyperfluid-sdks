# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class CreateAppInstanceCrdRequestBody(BaseModel):
    """The `CreateAppInstanceCrdRequestBody` object."""

    slug: str
    """DNS-1123 slug — also the CRD object name in the org namespace, and the
    initial display name (override later via `PATCH .../app-instances/{slug}`)."""

    template_name: str
    """Name of the `AppTemplate` to instantiate."""

    template_version: str
    """Semver version declared in `AppTemplate.spec.metadata.version`."""

    parameters: t.Any = None
    """Concrete parameter values. Keys must match `AppTemplate.spec.parameters[*].name`.
    Validation against the declared parameter schema happens in the operator."""
