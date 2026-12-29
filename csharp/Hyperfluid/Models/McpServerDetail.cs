// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>McpServerDetail</c> object.</summary>
public sealed partial record McpServerDetail
{
    /// <summary>The <c>all_approved_tools</c> property.</summary>
    [JsonPropertyName("all_approved_tools")]
    public required bool AllApprovedTools { get; init; }

    /// <summary>The <c>certifications</c> property.</summary>
    [JsonPropertyName("certifications")]
    public required IReadOnlyList<McpCertificationView> Certifications { get; init; }

    /// <summary>
    /// Address for an agent, <c>null</c> when the installation publishes no gateway.
    /// </summary>
    [JsonPropertyName("connection_url")]
    public string? ConnectionUrl { get; init; }

    /// <summary>The <c>credential</c> property.</summary>
    [JsonPropertyName("credential")]
    public required McpServerCredentialView Credential { get; init; }

    /// <summary>The <c>effective_limits</c> property.</summary>
    [JsonPropertyName("effective_limits")]
    public required McpEffectiveLimits EffectiveLimits { get; init; }

    /// <summary>
    /// Send it back with an update.
    /// </summary>
    [JsonPropertyName("generation")]
    public required long Generation { get; init; }

    /// <summary>The <c>limits</c> property.</summary>
    [JsonPropertyName("limits")]
    public McpLimits? Limits { get; init; }

    /// <summary>The <c>platform_limits</c> property.</summary>
    [JsonPropertyName("platform_limits")]
    public required McpEffectiveLimits PlatformLimits { get; init; }

    /// <summary>The <c>summary</c> property.</summary>
    [JsonPropertyName("summary")]
    public required McpServerSummary Summary { get; init; }

    /// <summary>
    /// Send it back with a credential.
    /// </summary>
    [JsonPropertyName("target_generation")]
    public long? TargetGeneration { get; init; }

    /// <summary>
    /// Every approved tool, and the enabled ones that are not any more.
    /// </summary>
    [JsonPropertyName("tools")]
    public required IReadOnlyList<McpServerTool> Tools { get; init; }

    /// <summary>The <c>write_tools_allowed</c> property.</summary>
    [JsonPropertyName("write_tools_allowed")]
    public required bool WriteToolsAllowed { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(McpServerDetail? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllApprovedTools, other.AllApprovedTools)
        && global::Hyperfluid.Equality.Equal(Certifications, other.Certifications)
        && global::Hyperfluid.Equality.Equal(ConnectionUrl, other.ConnectionUrl)
        && global::Hyperfluid.Equality.Equal(Credential, other.Credential)
        && global::Hyperfluid.Equality.Equal(EffectiveLimits, other.EffectiveLimits)
        && global::Hyperfluid.Equality.Equal(Generation, other.Generation)
        && global::Hyperfluid.Equality.Equal(Limits, other.Limits)
        && global::Hyperfluid.Equality.Equal(PlatformLimits, other.PlatformLimits)
        && global::Hyperfluid.Equality.Equal(Summary, other.Summary)
        && global::Hyperfluid.Equality.Equal(TargetGeneration, other.TargetGeneration)
        && global::Hyperfluid.Equality.Equal(Tools, other.Tools)
        && global::Hyperfluid.Equality.Equal(WriteToolsAllowed, other.WriteToolsAllowed)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllApprovedTools));
        hash.Add(global::Hyperfluid.Equality.Hash(Certifications));
        hash.Add(global::Hyperfluid.Equality.Hash(ConnectionUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(Credential));
        hash.Add(global::Hyperfluid.Equality.Hash(EffectiveLimits));
        hash.Add(global::Hyperfluid.Equality.Hash(Generation));
        hash.Add(global::Hyperfluid.Equality.Hash(Limits));
        hash.Add(global::Hyperfluid.Equality.Hash(PlatformLimits));
        hash.Add(global::Hyperfluid.Equality.Hash(Summary));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetGeneration));
        hash.Add(global::Hyperfluid.Equality.Hash(Tools));
        hash.Add(global::Hyperfluid.Equality.Hash(WriteToolsAllowed));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
