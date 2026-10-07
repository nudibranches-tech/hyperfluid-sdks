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
/// Audit payload for a preview session opened while the organization is in
/// audit mode with <c>PreviewPosture::Record</c>.
/// </summary>
/// <remarks>
/// The preview forwards arbitrary HTTP and WebSocket traffic to a port the
/// user chose, so its contents are outside every tap this feature installs.
/// What is recordable, and what a reviewer needs, is that the channel was
/// opened at all.
/// </remarks>
public sealed partial record WorkstationPreviewSessionLog
{
    /// <summary>
    /// Port the preview was authorized for.
    /// </summary>
    [JsonPropertyName("port")]
    public required int Port { get; init; }

    /// <summary>
    /// See [<c>WorkstationAgentRequestLog::resource_id</c>].
    /// </summary>
    [JsonPropertyName("resource_id")]
    public required string ResourceId { get; init; }

    /// <summary>
    /// Lifetime of the capability minted, in seconds. The preview cookie is
    /// the capability and the proxy re-runs no live check, so this is how long
    /// the unrecorded channel stayed open at most.
    /// </summary>
    [JsonPropertyName("ttl_seconds")]
    public required long TtlSeconds { get; init; }

    /// <summary>The <c>workstation_id</c> property.</summary>
    [JsonPropertyName("workstation_id")]
    public required Guid WorkstationId { get; init; }

    /// <summary>The <c>workstation_name</c> property.</summary>
    [JsonPropertyName("workstation_name")]
    public required string WorkstationName { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(WorkstationPreviewSessionLog? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(ResourceId, other.ResourceId)
        && global::Hyperfluid.Equality.Equal(TtlSeconds, other.TtlSeconds)
        && global::Hyperfluid.Equality.Equal(WorkstationId, other.WorkstationId)
        && global::Hyperfluid.Equality.Equal(WorkstationName, other.WorkstationName)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceId));
        hash.Add(global::Hyperfluid.Equality.Hash(TtlSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkstationId));
        hash.Add(global::Hyperfluid.Equality.Hash(WorkstationName));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
