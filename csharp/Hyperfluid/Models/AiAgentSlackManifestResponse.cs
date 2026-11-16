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
/// What a Slack workspace needs to host this agent's app.
/// </summary>
public sealed partial record AiAgentSlackManifestResponse
{
    /// <summary>
    /// The scope of the app-level token to create by hand (a manifest cannot).
    /// </summary>
    [JsonPropertyName("app_token_scope")]
    public required string AppTokenScope { get; init; }

    /// <summary>
    /// The app manifest, YAML, named after the agent: paste it in "Create New App →
    /// From a manifest".
    /// </summary>
    [JsonPropertyName("manifest")]
    public required string Manifest { get; init; }

    /// <summary>
    /// What the workspace admin should know before installing it.
    /// </summary>
    [JsonPropertyName("notes")]
    public required IReadOnlyList<string> Notes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentSlackManifestResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AppTokenScope, other.AppTokenScope)
        && global::Hyperfluid.Equality.Equal(Manifest, other.Manifest)
        && global::Hyperfluid.Equality.Equal(Notes, other.Notes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AppTokenScope));
        hash.Add(global::Hyperfluid.Equality.Hash(Manifest));
        hash.Add(global::Hyperfluid.Equality.Hash(Notes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
