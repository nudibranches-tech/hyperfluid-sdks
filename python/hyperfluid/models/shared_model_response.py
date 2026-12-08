# this file is @generated
from __future__ import annotations

import dataclasses
import typing as t

from ..serialization import BaseModel

if t.TYPE_CHECKING:
    from .decision_surface import DecisionSurface
    from .model_protocol import ModelProtocol
    from .reasoning_kind import ReasoningKind


@dataclasses.dataclass(kw_only=True)
class SharedModelResponse(BaseModel):
    """The `SharedModelResponse` object."""

    cpu: str
    """CPU resources"""

    gpu: int
    """GPU count — one container's limit, so a per-pod figure. Multiply by
    `replicas` for what the model occupies cluster-wide."""

    kind: str
    """`"model"` for a raw shared model, `"flavor"` for a platform-owned
    `ModelFlavor` binding (ADR-0032). Existing entries carry `kind:
    "model"` and `None` for the fields below, so this stays
    backward-compatible for callers that don't know about flavors yet."""

    memory: str
    """Memory resources"""

    model_type: str
    """Model type (generation, embedding, ocr)"""

    name: str
    """InferenceService name (or external-model name), or a flavor's public
    routing name when `kind == "flavor"`"""

    phase: str
    """Current phase (Ready, Provisioning, Failed) — or a flavor's phase
    (Bound, Degraded, Unbound) when `kind == "flavor"`"""

    runtime: str
    """Inference engine (`vllm`, `sglang`, `tgi`, …), `external` for a model
    hosted off-cluster, or `unknown` when the serving's spec names none."""

    active_model: str | None = None
    """Flavor-only: the highest-weight ready target's shared-model name (the
    one shown to users as "active")."""

    context_tokens: int | None = None
    """Served context window; a flavor carries its active target's."""

    decision_price_micro_credits: int | None = None
    """Price of one decision in micro-credits, as the gateway bills it: the
    serving's own price, else the gateway default for a decision model. A
    decision flavor carries its active target's. `null` when no decision
    price applies to the row."""

    decision_surfaces: list[DecisionSurface] | None = None
    """Decision surfaces the serving declares (`systemone`, `chat-logprobs`,
    `score`); a decision flavor carries its active target's. Empty for a
    model that declares none — a generation model still answers decisions
    through `chat-logprobs` without declaring it. `serde(default)` so a
    gateway that predates decision models parses as "none declared"."""

    default_reasoning_effort: str | None = None
    """The effort that runs when a request names none, one of
    `reasoning_efforts`; a flavor carries its active target's. `null` when
    the model declares no default. `serde(default)` for a gateway that
    predates the field."""

    endpoint: str | None = None
    """Endpoint URL"""

    max_output_tokens: int | None = None
    """Output limit the serving reports to clients (a flavor carries its
    active target's); `null` when unknown. `serde(default)` for a gateway
    that predates the field."""

    max_replicas: int | None = None
    """Autoscaler ceiling (`spec.scaling.maxReplicas`, or a classic
    InferenceService's `predictor.maxReplicas`); `null` when the pod count
    is fixed."""

    protocol: ModelProtocol | None = None

    quantization: str | None = None
    """Quantization label of the served weights (`FP8`, `AWQ`, `Q4_K_M`…); a
    flavor carries its active target's. `null` when unknown. `serde(default)`
    for a gateway that predates the field."""

    reasoning_efforts: list[str] | None = None
    """Reasoning efforts the serving declares (a flavor carries its active
    target's); empty = no effort menu. `serde(default)` for a gateway that
    predates the field."""

    reasoning_kind: ReasoningKind | None = None

    replicas: int | None = None
    """Pods behind the serving: `1` for the ordinary single-pod serving, `0`
    for one scaled to zero, the autoscaler's floor when `max_replicas` is
    set. `null` when there is no serving to measure — an externally-hosted
    model, or a `kind: "flavor"` row, which names a binding rather than a
    deployment."""

    servable: bool | None = None
    """Whether the platform can actually serve traffic to this model.

    The default is `true`, NOT `serde`'s default for a `bool`. This struct
    also parses the gateway's catalog JSON, and during a rollout the
    gateway may still be a build that predates the field: defaulting to
    `false` there would mark every model unservable at once and empty every
    picker in the console. "Assume usable unless told otherwise" is the
    only safe direction for a compatibility default.

    This is a read-only response DTO, not a CRD spec — the platform rule
    against persisting a default into a `spec` does not apply: nothing here
    is ever written back to Kubernetes."""

    served_model_name: str | None = None
    """Served model name (the OpenAI `model` id)"""

    tool_calling: bool | None = None
    """Whether the model advertises tool calling; a flavor carries its active
    target's."""

    transcription_price_micro_credits_per_second: int | None = None
    """Price of one second of transcribed audio in micro-credits, as the
    gateway bills it: the serving's own price, else the gateway default.
    `null` on every row that is not a transcription model, and on a
    transcription row of a gateway that predates the field. `0` is a price:
    it means the model is free, not that none applies."""

    unservable_detail: str | None = None
    """Free-text detail for an administrator, when the platform has something
    specific to add beyond the code. `null` unless the gateway filled it in."""

    unservable_reason: str | None = None
    """Stable machine code for why not (`unsupported_protocol` /
    `unknown_protocol`), `null` when `servable`. The console translates the
    code; the operator branches on it."""
