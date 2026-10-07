# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ConditionPrincipalAttributeEqualsVariant(BaseModel):
    """Applies only if the principal carries attribute `key` with `value` among
    its values. Sourced from the identity: curated claims (`email`,
    `email_domain`, `client_id`) and the user's per-org RLS attributes
    (`namespace::value`, grouped by namespace — e.g. `region == "occitanie"`)."""

    key: str

    kind: t.Literal["principal_attribute_equals"] = "principal_attribute_equals"

    value: str
