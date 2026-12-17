// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Operator-owned runtime state read straight off the <c>Airflow</c> CR status —
/// the fields the console DB does not cache (task namespace, network mode,
/// public host) travel through here.
/// </summary>
public sealed partial record AirflowCrdStatusResponse
{
    /// <summary>The <c>dag_bucket</c> property.</summary>
    [JsonPropertyName("dag_bucket")]
    public string? DagBucket { get; init; }

    /// <summary>The <c>dags_refresh</c> property.</summary>
    [JsonPropertyName("dags_refresh")]
    public DagsRefreshResponse? DagsRefresh { get; init; }

    /// <summary>
    /// The network paths of the environment's custom egress hosts, as the
    /// operator last rendered them (<c>status.externalEgress</c>). Empty when there
    /// is none.
    /// </summary>
    /// <remarks>
    /// Not <c>required</c> in the schema: a client generated from this spec must
    /// still decode the body of a console that predates the field. Absent
    /// means empty.
    /// </remarks>
    [JsonPropertyName("external_egress")]
    public IReadOnlyList<ExternalEgressPathResponse>? ExternalEgress { get; init; }

    /// <summary>
    /// Whether <c>external_egress</c> was planned from the spec as it is now (C31):
    /// <c>false</c> only for an environment with host entries (in the spec or
    /// published) whose <c>status.externalEgressGeneration</c> is absent or differs
    /// from <c>metadata.generation</c>. While <c>false</c>, every spec entry reads
    /// pending, and a published entry the spec no longer carries may still be
    /// open (an operator that does not plan host entries, or has not yet).
    /// </summary>
    /// <remarks>
    /// Not <c>required</c> in the schema, like <c>external_egress</c>; absent means
    /// current.
    /// </remarks>
    [JsonPropertyName("external_egress_current")]
    public bool? ExternalEgressCurrent { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>
    /// <c>ingress</c> or <c>httproute</c>.
    /// </summary>
    [JsonPropertyName("network_mode")]
    public string? NetworkMode { get; init; }

    /// <summary>
    /// <c>Pending</c> | <c>Provisioning</c> | <c>Running</c> | <c>Sleeping</c> | <c>Error</c> | <c>Unknown</c>.
    /// </summary>
    [JsonPropertyName("phase")]
    public required string Phase { get; init; }

    /// <summary>
    /// Composed public hostname (<c>&lt;label&gt;.af.&lt;base&gt;</c>), identical in both
    /// network modes.
    /// </summary>
    [JsonPropertyName("public_host")]
    public string? PublicHost { get; init; }

    /// <summary>The <c>service_account</c> property.</summary>
    [JsonPropertyName("service_account")]
    public string? ServiceAccount { get; init; }

    /// <summary>
    /// <c>status.observedGeneration == metadata.generation</c>. Without it a spec
    /// the operator has not looked at yet and one it has looked at and cannot
    /// satisfy render identically, and a <c>waitReady</c>-style poller cannot tell
    /// a pre-patch read of <c>phase</c>/<c>message</c> from a converged one — mirrors
    /// <c>AirflowConnectionResponse::spec_observed</c> for the same reason.
    /// </summary>
    [JsonPropertyName("spec_observed")]
    public required bool SpecObserved { get; init; }

    /// <summary>
    /// Dedicated namespace the environment's task pods run in.
    /// </summary>
    [JsonPropertyName("task_namespace")]
    public string? TaskNamespace { get; init; }

    /// <summary>The <c>ui_permissions</c> property.</summary>
    [JsonPropertyName("ui_permissions")]
    public AirflowUiPermissionsResponse? UiPermissions { get; init; }

    /// <summary>
    /// Names from <c>egress.allowlists</c> the operator's last reconcile could not
    /// resolve to an <c>EgressAllowlist</c> of this Harbor. Empty is the healthy
    /// case; a name here reaches the task policy as nothing at all.
    /// </summary>
    [JsonPropertyName("unresolved_allowlists")]
    public required IReadOnlyList<string> UnresolvedAllowlists { get; init; }

    /// <summary>
    /// Public https URL of the UI; absent until the route is actually serving.
    /// </summary>
    [JsonPropertyName("web_url")]
    public string? WebUrl { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AirflowCrdStatusResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DagBucket, other.DagBucket)
        && global::Hyperfluid.Equality.Equal(DagsRefresh, other.DagsRefresh)
        && global::Hyperfluid.Equality.Equal(ExternalEgress, other.ExternalEgress)
        && global::Hyperfluid.Equality.Equal(ExternalEgressCurrent, other.ExternalEgressCurrent)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(NetworkMode, other.NetworkMode)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(PublicHost, other.PublicHost)
        && global::Hyperfluid.Equality.Equal(ServiceAccount, other.ServiceAccount)
        && global::Hyperfluid.Equality.Equal(SpecObserved, other.SpecObserved)
        && global::Hyperfluid.Equality.Equal(TaskNamespace, other.TaskNamespace)
        && global::Hyperfluid.Equality.Equal(UiPermissions, other.UiPermissions)
        && global::Hyperfluid.Equality.Equal(UnresolvedAllowlists, other.UnresolvedAllowlists)
        && global::Hyperfluid.Equality.Equal(WebUrl, other.WebUrl)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DagBucket));
        hash.Add(global::Hyperfluid.Equality.Hash(DagsRefresh));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalEgress));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalEgressCurrent));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(NetworkMode));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(PublicHost));
        hash.Add(global::Hyperfluid.Equality.Hash(ServiceAccount));
        hash.Add(global::Hyperfluid.Equality.Hash(SpecObserved));
        hash.Add(global::Hyperfluid.Equality.Hash(TaskNamespace));
        hash.Add(global::Hyperfluid.Equality.Hash(UiPermissions));
        hash.Add(global::Hyperfluid.Equality.Hash(UnresolvedAllowlists));
        hash.Add(global::Hyperfluid.Equality.Hash(WebUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
