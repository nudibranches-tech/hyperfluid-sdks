# this file is @generated
from __future__ import annotations

import dataclasses
from uuid import UUID

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class SecretRef(BaseModel):
    """A Passe-Partout secret, addressed the way the secret store addresses one:
    `organizations/{organization_id}/{secret_id}`.

    Deliberately not `hf_lib_domain_core::dev_workstations::crd::ScmSecretRef`,
    which carries the same two fields for the agent's model key: that one is
    named for source-control credentials, lives in the workstation module, and
    derives neither `PartialEq` nor `ToSchema`, both of which this needs. Kept
    structurally identical so the two can be merged if a neutral home appears."""

    organization_id: UUID

    secret_id: UUID
