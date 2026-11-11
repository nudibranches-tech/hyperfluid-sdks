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
/// Allowed reads or lists of one platform service account, one session and one
/// operation on one bucket, that the S3 gateway folded into one record
/// (s0 ADR-011, hyperfluid ADR-0047 D6). It names the volume, not the objects.
/// </summary>
public sealed partial record S3GatewayAccessSummaryLog
{
    /// <summary>
    /// The access-key id the requests were signed with (never the secret).
    /// </summary>
    [JsonPropertyName("access_key_id")]
    public string? AccessKeyId { get; init; }

    /// <summary>
    /// <c>read_objects</c> | <c>list_objects</c> | <c>read</c>.
    /// </summary>
    [JsonPropertyName("action")]
    public required string Action { get; init; }

    /// <summary>The <c>backend_id</c> property.</summary>
    [JsonPropertyName("backend_id")]
    public required string BackendId { get; init; }

    /// <summary>The <c>bucket</c> property.</summary>
    [JsonPropertyName("bucket")]
    public required string Bucket { get; init; }

    /// <summary>
    /// The first folded request's decision id.
    /// </summary>
    [JsonPropertyName("decision_id")]
    public required string DecisionId { get; init; }

    /// <summary>
    /// RFC 3339: the earliest and latest decision times folded in.
    /// </summary>
    [JsonPropertyName("first_at")]
    public required string FirstAt { get; init; }

    /// <summary>The <c>last_at</c> property.</summary>
    [JsonPropertyName("last_at")]
    public required string LastAt { get; init; }

    /// <summary>The <c>method</c> property.</summary>
    [JsonPropertyName("method")]
    public required string Method { get; init; }

    /// <summary>
    /// The control plane's name for the bucket, when the bundle placed it.
    /// </summary>
    [JsonPropertyName("object_name")]
    public string? ObjectName { get; init; }

    /// <summary>
    /// The s3s operation, e.g. <c>GetObject</c>.
    /// </summary>
    [JsonPropertyName("operation")]
    public required string Operation { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>presigned</c> property.</summary>
    [JsonPropertyName("presigned")]
    public required bool Presigned { get; init; }

    /// <summary>The <c>requests</c> property.</summary>
    [JsonPropertyName("requests")]
    public required long Requests { get; init; }

    /// <summary>The <c>span_id</c> property.</summary>
    [JsonPropertyName("span_id")]
    public string? SpanId { get; init; }

    /// <summary>
    /// The service account's client id.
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
    public bool Equals(S3GatewayAccessSummaryLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AccessKeyId, other.AccessKeyId)
        && global::Hyperfluid.Equality.Equal(Action, other.Action)
        && global::Hyperfluid.Equality.Equal(BackendId, other.BackendId)
        && global::Hyperfluid.Equality.Equal(Bucket, other.Bucket)
        && global::Hyperfluid.Equality.Equal(DecisionId, other.DecisionId)
        && global::Hyperfluid.Equality.Equal(FirstAt, other.FirstAt)
        && global::Hyperfluid.Equality.Equal(LastAt, other.LastAt)
        && global::Hyperfluid.Equality.Equal(Method, other.Method)
        && global::Hyperfluid.Equality.Equal(ObjectName, other.ObjectName)
        && global::Hyperfluid.Equality.Equal(Operation, other.Operation)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Presigned, other.Presigned)
        && global::Hyperfluid.Equality.Equal(Requests, other.Requests)
        && global::Hyperfluid.Equality.Equal(SpanId, other.SpanId)
        && global::Hyperfluid.Equality.Equal(Subject, other.Subject)
        && global::Hyperfluid.Equality.Equal(Tenant, other.Tenant)
        && global::Hyperfluid.Equality.Equal(TraceId, other.TraceId)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AccessKeyId));
        hash.Add(global::Hyperfluid.Equality.Hash(Action));
        hash.Add(global::Hyperfluid.Equality.Hash(BackendId));
        hash.Add(global::Hyperfluid.Equality.Hash(Bucket));
        hash.Add(global::Hyperfluid.Equality.Hash(DecisionId));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstAt));
        hash.Add(global::Hyperfluid.Equality.Hash(LastAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Method));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectName));
        hash.Add(global::Hyperfluid.Equality.Hash(Operation));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Presigned));
        hash.Add(global::Hyperfluid.Equality.Hash(Requests));
        hash.Add(global::Hyperfluid.Equality.Hash(SpanId));
        hash.Add(global::Hyperfluid.Equality.Hash(Subject));
        hash.Add(global::Hyperfluid.Equality.Hash(Tenant));
        hash.Add(global::Hyperfluid.Equality.Hash(TraceId));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
