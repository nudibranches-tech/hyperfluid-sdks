# this file is @generated
from __future__ import annotations

import dataclasses

from ..serialization import BaseModel


@dataclasses.dataclass(kw_only=True)
class ForgejoRepoEntry(BaseModel):
    """A repository in the org's in-cluster Forgejo."""

    clone_url: str
    """In-cluster git clone URL. Feed this directly to the workstation's
    `repository.url` — it routes to the forge over the cluster network with
    no external egress.

    Shape: `http://ca-{forge_container_app}.{forge_namespace}.svc.cluster.local:3000/{full_name}.git`"""

    default_branch: str
    """Default branch — pre-fills the branch picker as a sensible starting point."""

    full_name: str
    """Canonical `owner/name` identifier (e.g. `default/my-service`)."""
