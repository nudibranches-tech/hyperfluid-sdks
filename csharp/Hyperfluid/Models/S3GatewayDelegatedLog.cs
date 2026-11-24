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
/// A request the S3 gateway delegated to the platform's control backend (bucket creation and
/// configuration) instead of evaluating policy and proxying it. The platform's control backend, not
/// the gateway's policy, decides it, so there is no policy input; this records what was asked and what the control backend
/// answered. <c>decision_id</c> is the gateway's request id, the <c>x-s0-request-id</c> the control
/// backend logs.
/// </summary>
public sealed partial record S3GatewayDelegatedLog
{
    /// <summary>
    /// The control backend's authorisation answer. False for <c>denied</c>, for a request it never
    /// answered and for an unreadable record.
    /// </summary>
    [JsonPropertyName("allow")]
    public required bool Allow { get; init; }

    /// <summary>The <c>backend_id</c> property.</summary>
    [JsonPropertyName("backend_id")]
    public required string BackendId { get; init; }

    /// <summary>The <c>backend_kind</c> property.</summary>
    [JsonPropertyName("backend_kind")]
    public required string BackendKind { get; init; }

    /// <summary>The <c>bucket</c> property.</summary>
    [JsonPropertyName("bucket")]
    public required string Bucket { get; init; }

    /// <summary>
    /// The S3 error code the control backend answered, when it was an error.
    /// </summary>
    [JsonPropertyName("control_error")]
    public string? ControlError { get; init; }

    /// <summary>
    /// The HTTP status the control backend answered; absent when it never did.
    /// </summary>
    [JsonPropertyName("control_status")]
    public int? ControlStatus { get; init; }

    /// <summary>The <c>decision_id</c> property.</summary>
    [JsonPropertyName("decision_id")]
    public required string DecisionId { get; init; }

    /// <summary>
    /// The s3s operation, e.g. <c>PutBucketCors</c>.
    /// </summary>
    [JsonPropertyName("operation")]
    public required string Operation { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>
    /// <c>allowed</c> | <c>error</c> | <c>denied</c>, the gateway's own classification of the request.
    /// </summary>
    [JsonPropertyName("outcome")]
    public required string Outcome { get; init; }

    /// <summary>
    /// The gateway's note on whether it waited for a new bucket to appear in its bundle
    /// (CreateBucket) or to leave it (DeleteBucket), present on those two.
    /// </summary>
    [JsonPropertyName("placement_wait")]
    public string? PlacementWait { get; init; }

    /// <summary>The <c>reason</c> property.</summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>The <c>span_id</c> property.</summary>
    [JsonPropertyName("span_id")]
    public string? SpanId { get; init; }

    /// <summary>
    /// The caller as the gateway authenticated it, e.g. <c>sa:alice</c>.
    /// </summary>
    [JsonPropertyName("subject")]
    public required string Subject { get; init; }

    /// <summary>The <c>tenant</c> property.</summary>
    [JsonPropertyName("tenant")]
    public required string Tenant { get; init; }

    /// <summary>The <c>trace_id</c> property.</summary>
    [JsonPropertyName("trace_id")]
    public string? TraceId { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(S3GatewayDelegatedLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Allow, other.Allow)
        && global::Hyperfluid.Equality.Equal(BackendId, other.BackendId)
        && global::Hyperfluid.Equality.Equal(BackendKind, other.BackendKind)
        && global::Hyperfluid.Equality.Equal(Bucket, other.Bucket)
        && global::Hyperfluid.Equality.Equal(ControlError, other.ControlError)
        && global::Hyperfluid.Equality.Equal(ControlStatus, other.ControlStatus)
        && global::Hyperfluid.Equality.Equal(DecisionId, other.DecisionId)
        && global::Hyperfluid.Equality.Equal(Operation, other.Operation)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(PlacementWait, other.PlacementWait)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(SpanId, other.SpanId)
        && global::Hyperfluid.Equality.Equal(Subject, other.Subject)
        && global::Hyperfluid.Equality.Equal(Tenant, other.Tenant)
        && global::Hyperfluid.Equality.Equal(TraceId, other.TraceId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Allow));
        hash.Add(global::Hyperfluid.Equality.Hash(BackendId));
        hash.Add(global::Hyperfluid.Equality.Hash(BackendKind));
        hash.Add(global::Hyperfluid.Equality.Hash(Bucket));
        hash.Add(global::Hyperfluid.Equality.Hash(ControlError));
        hash.Add(global::Hyperfluid.Equality.Hash(ControlStatus));
        hash.Add(global::Hyperfluid.Equality.Hash(DecisionId));
        hash.Add(global::Hyperfluid.Equality.Hash(Operation));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(PlacementWait));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(SpanId));
        hash.Add(global::Hyperfluid.Equality.Hash(Subject));
        hash.Add(global::Hyperfluid.Equality.Hash(Tenant));
        hash.Add(global::Hyperfluid.Equality.Hash(TraceId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
