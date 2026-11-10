# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .rabbit_mq_plugin import RabbitMqPlugin, RabbitMqPluginLiteral
    from .resource_requirements_spec import (
        ResourceRequirementsSpec,
        ResourceRequirementsSpecParam,
    )


@dataclasses.dataclass(kw_only=True)
class CreateHfRabbitMqCrdRequestBody(BaseModel):
    """The `CreateHfRabbitMqCrdRequestBody` object."""

    name: str
    """Must be a valid RFC 1035 label: lowercase, starts with a letter, ends
    with a letter or digit, only letters/digits/hyphens in between."""

    description: str | None | Unset = UNSET
    """Optional description (DB-only)."""

    image: str | None | Unset = UNSET
    """RabbitMQ container image. Omit to track the platform default, which is
    resolved at reconcile time. Do NOT materialise it here, or the value is
    persisted into the CRD spec and frozen (see CLAUDE.md)."""

    plugins: t.Sequence[RabbitMqPlugin | RabbitMqPluginLiteral] | None | Unset = UNSET
    """Optional plugins to enable, from the fixed allowlist."""

    replicas: int | None | Unset = UNSET
    """Number of broker nodes: 1, 3 or 5. Omit to track the platform default,
    which is resolved at reconcile time (never materialised here)."""

    resources: (
        ResourceRequirementsSpec | ResourceRequirementsSpecParam | None | Unset
    ) = UNSET

    storage: str | None | Unset = UNSET
    """Volume size per node, a whole Kubernetes quantity such as "20Gi". Omit
    to track the platform default."""

    tags: list[str] | None = None
    """User-defined tags (DB-only)."""


class _CreateHfRabbitMqCrdRequestBodyParamRequired(t.TypedDict):
    name: str
    """Must be a valid RFC 1035 label: lowercase, starts with a letter, ends
    with a letter or digit, only letters/digits/hyphens in between."""


class CreateHfRabbitMqCrdRequestBodyParam(
    _CreateHfRabbitMqCrdRequestBodyParamRequired, total=False
):
    """The JSON of :class:`CreateHfRabbitMqCrdRequestBody` as a dict, keyed by its JSON names: methods take either."""

    description: str | None
    """Optional description (DB-only)."""

    image: str | None
    """RabbitMQ container image. Omit to track the platform default, which is
    resolved at reconcile time. Do NOT materialise it here, or the value is
    persisted into the CRD spec and frozen (see CLAUDE.md)."""

    plugins: t.Sequence[RabbitMqPlugin | RabbitMqPluginLiteral] | None
    """Optional plugins to enable, from the fixed allowlist."""

    replicas: int | None
    """Number of broker nodes: 1, 3 or 5. Omit to track the platform default,
    which is resolved at reconcile time (never materialised here)."""

    resources: ResourceRequirementsSpec | ResourceRequirementsSpecParam | None

    storage: str | None
    """Volume size per node, a whole Kubernetes quantity such as "20Gi". Omit
    to track the platform default."""

    tags: list[str]
    """User-defined tags (DB-only)."""
