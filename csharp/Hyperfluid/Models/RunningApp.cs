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
/// What runs in an environment, read from its app (never from the release it should run).
/// </summary>
public sealed partial record RunningApp
{
    /// <summary>
    /// The platform URL of the app.
    /// </summary>
    [JsonPropertyName("endpoint")]
    public string? Endpoint { get; init; }

    /// <summary>The <c>health_path</c> property.</summary>
    [JsonPropertyName("health_path")]
    public string? HealthPath { get; init; }

    /// <summary>The <c>image_digest</c> property.</summary>
    [JsonPropertyName("image_digest")]
    public string? ImageDigest { get; init; }

    /// <summary>The <c>image_repository</c> property.</summary>
    [JsonPropertyName("image_repository")]
    public required string ImageRepository { get; init; }

    /// <summary>The <c>image_tag</c> property.</summary>
    [JsonPropertyName("image_tag")]
    public required string ImageTag { get; init; }

    /// <summary>
    /// The primary port (<c>http</c>), else the first.
    /// </summary>
    [JsonPropertyName("port")]
    public int? Port { get; init; }

    /// <summary>
    /// The app is reachable from the internet.
    /// </summary>
    [JsonPropertyName("public")]
    public required bool Public { get; init; }

    /// <summary>
    /// When the app last became ready or stopped being ready, as its status records it; absent
    /// when it records none.
    /// </summary>
    [JsonPropertyName("ready_changed_at")]
    public DateTimeOffset? ReadyChangedAt { get; init; }

    /// <summary>
    /// The replicas that run its current spec and are ready.
    /// </summary>
    [JsonPropertyName("ready_replicas")]
    public required int ReadyReplicas { get; init; }

    /// <summary>
    /// The replicas the app asks for.
    /// </summary>
    [JsonPropertyName("replicas")]
    public required int Replicas { get; init; }

    /// <summary>The <c>volumes</c> property.</summary>
    [JsonPropertyName("volumes")]
    public required IReadOnlyList<RunningVolume> Volumes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RunningApp? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Endpoint, other.Endpoint)
        && global::Hyperfluid.Equality.Equal(HealthPath, other.HealthPath)
        && global::Hyperfluid.Equality.Equal(ImageDigest, other.ImageDigest)
        && global::Hyperfluid.Equality.Equal(ImageRepository, other.ImageRepository)
        && global::Hyperfluid.Equality.Equal(ImageTag, other.ImageTag)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(Public, other.Public)
        && global::Hyperfluid.Equality.Equal(ReadyChangedAt, other.ReadyChangedAt)
        && global::Hyperfluid.Equality.Equal(ReadyReplicas, other.ReadyReplicas)
        && global::Hyperfluid.Equality.Equal(Replicas, other.Replicas)
        && global::Hyperfluid.Equality.Equal(Volumes, other.Volumes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Endpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(HealthPath));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageDigest));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageRepository));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageTag));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(Public));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadyChangedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadyReplicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Replicas));
        hash.Add(global::Hyperfluid.Equality.Hash(Volumes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
