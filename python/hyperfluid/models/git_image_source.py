# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import UNSET, BaseModel, Unset

if t.TYPE_CHECKING:
    from .git_provider import GitProvider
    from .git_ref import GitRef
    from .secret_manager_ref import SecretManagerRef
    from .sync_policy import SyncPolicy


@dataclasses.dataclass(kw_only=True)
class GitImageSource(BaseModel):
    """A repository file (`hyperfluid.toml`) that declares the app's image.

    Every optional field is a platform default when absent, resolved at
    reconcile and never written into the spec."""

    _JSON_KEYS: t.ClassVar[t.Mapping[str, str]] = {
        "base_url": "baseUrl",
        "interval_seconds": "intervalSeconds",
        "sync_policy": "syncPolicy",
    }

    credential: SecretManagerRef

    provider: GitProvider

    repository: str
    """Repository path on the provider, e.g. `acme/orders-api` (GitLab: the
    full group path)."""

    base_url: str | None | Unset = UNSET
    """API base URL of a self-hosted provider (GitHub Enterprise, self-managed
    GitLab, external Forgejo). Absent means the provider's public host, or
    the organization's own Forgejo."""

    container: str | None | Unset = UNSET
    """Key of the `[containers.<key>]` entry this app reads. Absent means the
    ContainerApp's name."""

    interval_seconds: int | None | Unset = UNSET
    """Seconds between two checks, at least 300. Absent means 300."""

    path: str | None | Unset = UNSET
    """Path of the file in the repository. Absent means `hyperfluid.toml`."""

    ref: GitRef | None | Unset = UNSET

    sync_policy: SyncPolicy | None | Unset = UNSET
