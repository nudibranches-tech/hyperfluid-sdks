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
/// One tool call of an audit agent. Tokens only: an agent label of the
/// runner's (<c>coordinator</c>, <c>agent-&lt;n&gt;</c>), a tool, and what it worked on (a path
/// in the audited repository, or under <c>out/</c>, <c>prior/</c>, <c>skill/</c>; a search
/// pattern; the kind of agent a <c>task</c> delegated to). Never the model's prose.
/// Render it as text.
/// </summary>
public sealed partial record RedTeamActivityEventResponse
{
    /// <summary>The <c>agent</c> property.</summary>
    [JsonPropertyName("agent")]
    public required string Agent { get; init; }

    /// <summary>The <c>at</c> property.</summary>
    [JsonPropertyName("at")]
    public required DateTimeOffset At { get; init; }

    /// <summary>The <c>target</c> property.</summary>
    [JsonPropertyName("target")]
    public string? Target { get; init; }

    /// <summary>
    /// <c>read</c>, <c>grep</c>, <c>glob</c>, <c>list</c>, <c>task</c>, <c>write</c>, <c>edit</c>, <c>todowrite</c>
    /// or <c>hf_validate</c>.
    /// </summary>
    [JsonPropertyName("tool")]
    public required string Tool { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamActivityEventResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Agent, other.Agent)
        && global::Hyperfluid.Equality.Equal(At, other.At)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(Tool, other.Tool)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Agent));
        hash.Add(global::Hyperfluid.Equality.Hash(At));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(Tool));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
