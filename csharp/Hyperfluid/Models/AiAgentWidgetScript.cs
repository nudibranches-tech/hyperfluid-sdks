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
/// The script this console serves, for the snippet. Paths are relative to the
/// console's own origin.
/// </summary>
public sealed partial record AiAgentWidgetScript
{
    /// <summary>
    /// The content id in <c>pinned_path</c> (16 hex characters of the bundle's sha256).
    /// </summary>
    [JsonPropertyName("build")]
    public required string Build { get; init; }

    /// <summary>
    /// <c>/widget/v1/agent.js</c>: follows fixes.
    /// </summary>
    [JsonPropertyName("floating_path")]
    public required string FloatingPath { get; init; }

    /// <summary>
    /// <c>sha384-…</c>, the <c>integrity</c> attribute of the pinned tag.
    /// </summary>
    [JsonPropertyName("integrity")]
    public required string Integrity { get; init; }

    /// <summary>
    /// <c>/widget/v&lt;version&gt;/&lt;build&gt;/agent.js</c>: immutable, for the SRI form. Content
    /// addressed: a new build is a new path, and this console serves only its own
    /// build, so a pinned tag must be copied again after a console upgrade. The
    /// floating path is the default to offer.
    /// </summary>
    [JsonPropertyName("pinned_path")]
    public required string PinnedPath { get; init; }

    /// <summary>The <c>version</c> property.</summary>
    [JsonPropertyName("version")]
    public required string Version { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentWidgetScript? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Build, other.Build)
        && global::Hyperfluid.Equality.Equal(FloatingPath, other.FloatingPath)
        && global::Hyperfluid.Equality.Equal(Integrity, other.Integrity)
        && global::Hyperfluid.Equality.Equal(PinnedPath, other.PinnedPath)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Build));
        hash.Add(global::Hyperfluid.Equality.Hash(FloatingPath));
        hash.Add(global::Hyperfluid.Equality.Hash(Integrity));
        hash.Add(global::Hyperfluid.Equality.Hash(PinnedPath));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
