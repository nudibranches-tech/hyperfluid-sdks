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
/// What a release runs, copied into the release when it is built.
/// </summary>
public sealed partial record Runtime
{
    /// <summary>The <c>args</c> property.</summary>
    [JsonPropertyName("args")]
    public required IReadOnlyList<string> Args { get; init; }

    /// <summary>The <c>command</c> property.</summary>
    [JsonPropertyName("command")]
    public required IReadOnlyList<string> Command { get; init; }

    /// <summary>
    /// The health check path; empty for a <c>job</c> part.
    /// </summary>
    [JsonPropertyName("health_path")]
    public required string HealthPath { get; init; }

    /// <summary>
    /// The manifest digest the image is pinned by (<c>sha256:…</c>), read from the registry by the
    /// Build: the app runs <c>repository:tag@digest</c>, so a moved tag never changes what runs.
    /// </summary>
    [JsonPropertyName("image_digest")]
    public string? ImageDigest { get; init; }

    /// <summary>The <c>image_repository</c> property.</summary>
    [JsonPropertyName("image_repository")]
    public required string ImageRepository { get; init; }

    /// <summary>The <c>image_tag</c> property.</summary>
    [JsonPropertyName("image_tag")]
    public required string ImageTag { get; init; }

    /// <summary>The <c>persistence</c> property.</summary>
    [JsonPropertyName("persistence")]
    public Persistence? Persistence { get; init; }

    /// <summary>
    /// The port the part listens on; 0 for a <c>job</c> part, which listens on none.
    /// </summary>
    [JsonPropertyName("port")]
    public required int Port { get; init; }

    /// <summary>
    /// When a <c>job</c> part runs (its cron schedule): the app is a CronJob. Absent for a part that
    /// serves, so the runtime of a <c>web</c>/<c>service</c> part (and every release hash before job parts)
    /// stays byte-identical.
    /// </summary>
    [JsonPropertyName("schedule")]
    public string? Schedule { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(Runtime? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Args, other.Args)
        && global::Hyperfluid.Equality.Equal(Command, other.Command)
        && global::Hyperfluid.Equality.Equal(HealthPath, other.HealthPath)
        && global::Hyperfluid.Equality.Equal(ImageDigest, other.ImageDigest)
        && global::Hyperfluid.Equality.Equal(ImageRepository, other.ImageRepository)
        && global::Hyperfluid.Equality.Equal(ImageTag, other.ImageTag)
        && global::Hyperfluid.Equality.Equal(Persistence, other.Persistence)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(Schedule, other.Schedule)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Args));
        hash.Add(global::Hyperfluid.Equality.Hash(Command));
        hash.Add(global::Hyperfluid.Equality.Hash(HealthPath));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageDigest));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageRepository));
        hash.Add(global::Hyperfluid.Equality.Hash(ImageTag));
        hash.Add(global::Hyperfluid.Equality.Hash(Persistence));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(Schedule));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
