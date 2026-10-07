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
/// A request the S3 gateway refused at its pre-policy gate. There is no
/// principal to attribute it to (an unsigned request, a forged or expired
/// credential); the org is the gateway's own, stamped by the operator, so the
/// event reads as "an access attempt against this org's gateway".
/// </summary>
public sealed partial record S3GatewayGateDeniedLog
{
    /// <summary>
    /// The access-key id presented, when one was (never the secret).
    /// </summary>
    [JsonPropertyName("access_key_id")]
    public string? AccessKeyId { get; init; }

    /// <summary>The <c>decision_id</c> property.</summary>
    [JsonPropertyName("decision_id")]
    public required string DecisionId { get; init; }

    /// <summary>
    /// The s3s operation the request resolved to, e.g. <c>ListObjectsV2</c>.
    /// </summary>
    [JsonPropertyName("operation")]
    public required string Operation { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>The <c>span_id</c> property.</summary>
    [JsonPropertyName("span_id")]
    public string? SpanId { get; init; }

    /// <summary>
    /// <c>anonymous</c> | <c>operation_not_enforced</c> | <c>identity_rejected</c> | <c>tenant_not_routable</c>.
    /// </summary>
    [JsonPropertyName("stage")]
    public required string Stage { get; init; }

    /// <summary>
    /// Gate denials the gateway rate-limited away since the last one it
    /// recorded; non-zero means the stream is sampled.
    /// </summary>
    [JsonPropertyName("suppressed_since_last")]
    public required long SuppressedSinceLast { get; init; }

    /// <summary>The <c>tenant</c> property.</summary>
    [JsonPropertyName("tenant")]
    public string? Tenant { get; init; }

    /// <summary>The <c>trace_id</c> property.</summary>
    [JsonPropertyName("trace_id")]
    public string? TraceId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(S3GatewayGateDeniedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccessKeyId, other.AccessKeyId)
        && global::Hyperfluid.Equality.Equal(DecisionId, other.DecisionId)
        && global::Hyperfluid.Equality.Equal(Operation, other.Operation)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(SpanId, other.SpanId)
        && global::Hyperfluid.Equality.Equal(Stage, other.Stage)
        && global::Hyperfluid.Equality.Equal(SuppressedSinceLast, other.SuppressedSinceLast)
        && global::Hyperfluid.Equality.Equal(Tenant, other.Tenant)
        && global::Hyperfluid.Equality.Equal(TraceId, other.TraceId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccessKeyId));
        hash.Add(global::Hyperfluid.Equality.Hash(DecisionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Operation));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(SpanId));
        hash.Add(global::Hyperfluid.Equality.Hash(Stage));
        hash.Add(global::Hyperfluid.Equality.Hash(SuppressedSinceLast));
        hash.Add(global::Hyperfluid.Equality.Hash(Tenant));
        hash.Add(global::Hyperfluid.Equality.Hash(TraceId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
