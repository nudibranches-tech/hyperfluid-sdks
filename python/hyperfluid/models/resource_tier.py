# this file is @generated
import typing as t

from ..serialization import StrEnum


class ResourceTier(StrEnum):
    """Predefined resource tiers for container apps.

    A tier sells ONE number — `entitlement_cpu_millis`, what the customer
    buys and is billed for (ADR-0012 `requests × replicas`... except since
    #3628 the *billed* request is no longer the *scheduled* request: see
    below). `request`/`limit`/`bonus` are all DERIVED from it via
    [`CaasTierConfig`]'s ratios, never a hand-written per-tier pair:

    ```text
    vCPU sold  =  what the customer picks       ->  quota, invoice
      request  =  reserved_ratio of sold        ->  scheduler, density
      limit    =  max(limit_ratio * sold,
                       limit_floor_millis)      ->  ceiling, burst given away
    ```

    The ratios are PLATFORM configuration ([`CaasTierConfig`]), not code —
    they were measured on one cluster (chimera / `hyperfluid.cloud`) and must
    not silently apply to every deployment this image ships to. Every method
    below that derives request/limit/bonus takes the deployment's
    `CaasTierConfig` explicitly rather than reading a hardcoded constant.

    Memory limits are always equal to memory requests — RAM does not get the
    ceiling's gift (it is incompressible; granting headroom above the
    reservation would make the pod evictable under pressure)."""

    NANO = "nano"
    MICRO = "micro"
    SMALL = "small"
    MEDIUM = "medium"
    LARGE = "large"
    XLARGE = "xlarge"
    VALUE_2XLARGE = "2xlarge"
    VALUE_4XLARGE = "4xlarge"


ResourceTierLiteral: t.TypeAlias = t.Literal[
    "nano", "micro", "small", "medium", "large", "xlarge", "2xlarge", "4xlarge"
]
"""The values of :class:`ResourceTier`, which arguments take as plain strings too."""
