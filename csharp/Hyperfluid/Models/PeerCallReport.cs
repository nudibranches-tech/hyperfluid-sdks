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
/// What the gateway reports about one call with a peer.
/// </summary>
public sealed partial record PeerCallReport
{
    /// <summary>The <c>data_tags</c> property.</summary>
    [JsonPropertyName("data_tags")]
    public IReadOnlyList<string>? DataTags { get; init; }

    /// <summary>The <c>direction</c> property.</summary>
    [JsonPropertyName("direction")]
    public required PeerCallDirection Direction { get; init; }

    /// <summary>The <c>duration_ms</c> property.</summary>
    [JsonPropertyName("duration_ms")]
    public long? DurationMs { get; init; }

    /// <summary>
    /// Id of the signed assertion, the same on both sides.
    /// </summary>
    [JsonPropertyName("jti")]
    public string? Jti { get; init; }

    /// <summary>
    /// The model as the assertion names it. Absent on the refusal of one we do
    /// not lend.
    /// </summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>
    /// The organization of *this* installation the call belongs to: the one
    /// that sent it, or the one that receives the calls of the peer.
    /// </summary>
    [JsonPropertyName("organization")]
    public string? Organization { get; init; }

    /// <summary>The <c>outcome</c> property.</summary>
    [JsonPropertyName("outcome")]
    public CallOutcome? Outcome { get; init; }

    /// <summary>
    /// Federation id of the peer. Absent on a call whose signature was not
    /// verified: nothing vouches for what it claims.
    /// </summary>
    [JsonPropertyName("peer")]
    public string? Peer { get; init; }

    /// <summary>
    /// A code of ours when the call did not succeed. Never text of the peer.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>
    /// Bytes of the signed body.
    /// </summary>
    [JsonPropertyName("request_bytes")]
    public long? RequestBytes { get; init; }

    /// <summary>
    /// Our own request id. Outbound only: the peer never sends its own.
    /// </summary>
    [JsonPropertyName("request_id")]
    public string? RequestId { get; init; }

    /// <summary>The <c>required_certifications</c> property.</summary>
    [JsonPropertyName("required_certifications")]
    public IReadOnlyList<string>? RequiredCertifications { get; init; }

    /// <summary>
    /// Bytes of the answer that were relayed.
    /// </summary>
    [JsonPropertyName("response_bytes")]
    public long? ResponseBytes { get; init; }

    /// <summary>
    /// Our own record of the peer (<c>InferenceSite</c>).
    /// </summary>
    [JsonPropertyName("site")]
    public string? Site { get; init; }

    /// <summary>
    /// Pseudonym of the tenant the peer calls for. Inbound only.
    /// </summary>
    [JsonPropertyName("subject")]
    public string? Subject { get; init; }

    /// <summary>The <c>usage</c> property.</summary>
    [JsonPropertyName("usage")]
    public PeerCallUsage? Usage { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PeerCallReport? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DataTags, other.DataTags)
        && global::Hyperfluid.Equality.Equal(Direction, other.Direction)
        && global::Hyperfluid.Equality.Equal(DurationMs, other.DurationMs)
        && global::Hyperfluid.Equality.Equal(Jti, other.Jti)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(Organization, other.Organization)
        && global::Hyperfluid.Equality.Equal(Outcome, other.Outcome)
        && global::Hyperfluid.Equality.Equal(Peer, other.Peer)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(RequestBytes, other.RequestBytes)
        && global::Hyperfluid.Equality.Equal(RequestId, other.RequestId)
        && global::Hyperfluid.Equality.Equal(RequiredCertifications, other.RequiredCertifications)
        && global::Hyperfluid.Equality.Equal(ResponseBytes, other.ResponseBytes)
        && global::Hyperfluid.Equality.Equal(Site, other.Site)
        && global::Hyperfluid.Equality.Equal(Subject, other.Subject)
        && global::Hyperfluid.Equality.Equal(Usage, other.Usage)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DataTags));
        hash.Add(global::Hyperfluid.Equality.Hash(Direction));
        hash.Add(global::Hyperfluid.Equality.Hash(DurationMs));
        hash.Add(global::Hyperfluid.Equality.Hash(Jti));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(Organization));
        hash.Add(global::Hyperfluid.Equality.Hash(Outcome));
        hash.Add(global::Hyperfluid.Equality.Hash(Peer));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(RequestId));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredCertifications));
        hash.Add(global::Hyperfluid.Equality.Hash(ResponseBytes));
        hash.Add(global::Hyperfluid.Equality.Hash(Site));
        hash.Add(global::Hyperfluid.Equality.Hash(Subject));
        hash.Add(global::Hyperfluid.Equality.Hash(Usage));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
