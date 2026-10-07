# this file is @generated
import typing as t

from ..serialization import StrEnum


class ResourceMode(StrEnum):
    """Governs what happens with the CPU rightsizing recommendation (#3635)
    computed for this app every 6h from its measured p95 CPU usage.

    This is a display/action policy read by the console — the operator never
    reads it, and it changes nothing about what gets rendered into the
    Deployment. `workload.resources` (request/limit/entitlement) remains the
    only spec the scheduler and the operator act on.

    - `Manual` — the recommendation is measured (see
      `container_app_rightsizing_recommendations`) but never surfaced.
    - `Advisory` (default) — the console shows a banner with the measured
      value and, for an under-sized app, a one-click path to the next tier;
      the customer decides whether to apply it.
    - `Managed` — reserved for #3637 (the platform applies the
      recommendation automatically). Not implemented yet: the console
      currently treats `Managed` the same as `Manual` (no surface) rather
      than pretending to manage something no job acts on."""

    MANUAL = "manual"
    ADVISORY = "advisory"
    MANAGED = "managed"


ResourceModeLiteral: t.TypeAlias = t.Literal["manual", "advisory", "managed"]
"""The values of :class:`ResourceMode`, which arguments take as plain strings too."""
