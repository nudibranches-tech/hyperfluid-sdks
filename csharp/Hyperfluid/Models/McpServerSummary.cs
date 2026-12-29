// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>McpServerSummary</c> object.</summary>
public sealed partial record McpServerSummary
{
    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>The <c>entry</c> property.</summary>
    [JsonPropertyName("entry")]
    public required string Entry { get; init; }

    /// <summary>The <c>missing_certifications</c> property.</summary>
    [JsonPropertyName("missing_certifications")]
    public required IReadOnlyList<string> MissingCertifications { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>publisher</c> property.</summary>
    [JsonPropertyName("publisher")]
    public string? Publisher { get; init; }

    /// <summary>
    /// The platform's word for <c>state</c>.
    /// </summary>
    [JsonPropertyName("reason")]
    public required string Reason { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required McpServerState State { get; init; }

    /// <summary>The <c>tools_approved</c> property.</summary>
    [JsonPropertyName("tools_approved")]
    public required long ToolsApproved { get; init; }

    /// <summary>The <c>tools_enabled</c> property.</summary>
    [JsonPropertyName("tools_enabled")]
    public required long ToolsEnabled { get; init; }

    /// <summary>The <c>write_tools_enabled</c> property.</summary>
    [JsonPropertyName("write_tools_enabled")]
    public required long WriteToolsEnabled { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(McpServerSummary? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Entry, other.Entry)
        && global::Hyperfluid.Equality.Equal(MissingCertifications, other.MissingCertifications)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Publisher, other.Publisher)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(ToolsApproved, other.ToolsApproved)
        && global::Hyperfluid.Equality.Equal(ToolsEnabled, other.ToolsEnabled)
        && global::Hyperfluid.Equality.Equal(WriteToolsEnabled, other.WriteToolsEnabled)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Entry));
        hash.Add(global::Hyperfluid.Equality.Hash(MissingCertifications));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Publisher));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(ToolsApproved));
        hash.Add(global::Hyperfluid.Equality.Hash(ToolsEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(WriteToolsEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
