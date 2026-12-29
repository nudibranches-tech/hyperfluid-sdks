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
/// A server the platform offers to the organization.
/// </summary>
public sealed partial record McpOfferedServer
{
    /// <summary>
    /// Whether the platform can serve it now.
    /// </summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>The <c>certifications</c> property.</summary>
    [JsonPropertyName("certifications")]
    public required IReadOnlyList<McpCertificationView> Certifications { get; init; }

    /// <summary>The <c>credential_mode</c> property.</summary>
    [JsonPropertyName("credential_mode")]
    public required McpCredentialMode CredentialMode { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>display_name</c> property.</summary>
    [JsonPropertyName("display_name")]
    public required string DisplayName { get; init; }

    /// <summary>
    /// Name of the catalog entry.
    /// </summary>
    [JsonPropertyName("entry")]
    public required string Entry { get; init; }

    /// <summary>The <c>limits</c> property.</summary>
    [JsonPropertyName("limits")]
    public required McpEffectiveLimits Limits { get; init; }

    /// <summary>
    /// Certifications the organization requires and this server does not have.
    /// </summary>
    [JsonPropertyName("missing_certifications")]
    public required IReadOnlyList<string> MissingCertifications { get; init; }

    /// <summary>
    /// Public address the organization's credential is sent to. <c>null</c> for a
    /// server run by the platform.
    /// </summary>
    [JsonPropertyName("origin")]
    public string? Origin { get; init; }

    /// <summary>The <c>publisher</c> property.</summary>
    [JsonPropertyName("publisher")]
    public string? Publisher { get; init; }

    /// <summary>
    /// Whether the server runs on this platform rather than at a third party.
    /// </summary>
    [JsonPropertyName("run_by_platform")]
    public required bool RunByPlatform { get; init; }

    /// <summary>
    /// Name of the organization's server for this entry, when it has one.
    /// </summary>
    [JsonPropertyName("server")]
    public string? Server { get; init; }

    /// <summary>
    /// A name no server of the organization ever had.
    /// </summary>
    [JsonPropertyName("suggested_name")]
    public required string SuggestedName { get; init; }

    /// <summary>The <c>suspended_by_platform</c> property.</summary>
    [JsonPropertyName("suspended_by_platform")]
    public required bool SuspendedByPlatform { get; init; }

    /// <summary>
    /// Send it back with the organization's credential.
    /// </summary>
    [JsonPropertyName("target_generation")]
    public long? TargetGeneration { get; init; }

    /// <summary>
    /// The approved tools.
    /// </summary>
    [JsonPropertyName("tools")]
    public required IReadOnlyList<McpOfferedTool> Tools { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(McpOfferedServer? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(Certifications, other.Certifications)
        && global::Hyperfluid.Equality.Equal(CredentialMode, other.CredentialMode)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(DisplayName, other.DisplayName)
        && global::Hyperfluid.Equality.Equal(Entry, other.Entry)
        && global::Hyperfluid.Equality.Equal(Limits, other.Limits)
        && global::Hyperfluid.Equality.Equal(MissingCertifications, other.MissingCertifications)
        && global::Hyperfluid.Equality.Equal(Origin, other.Origin)
        && global::Hyperfluid.Equality.Equal(Publisher, other.Publisher)
        && global::Hyperfluid.Equality.Equal(RunByPlatform, other.RunByPlatform)
        && global::Hyperfluid.Equality.Equal(Server, other.Server)
        && global::Hyperfluid.Equality.Equal(SuggestedName, other.SuggestedName)
        && global::Hyperfluid.Equality.Equal(SuspendedByPlatform, other.SuspendedByPlatform)
        && global::Hyperfluid.Equality.Equal(TargetGeneration, other.TargetGeneration)
        && global::Hyperfluid.Equality.Equal(Tools, other.Tools)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(Certifications));
        hash.Add(global::Hyperfluid.Equality.Hash(CredentialMode));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(DisplayName));
        hash.Add(global::Hyperfluid.Equality.Hash(Entry));
        hash.Add(global::Hyperfluid.Equality.Hash(Limits));
        hash.Add(global::Hyperfluid.Equality.Hash(MissingCertifications));
        hash.Add(global::Hyperfluid.Equality.Hash(Origin));
        hash.Add(global::Hyperfluid.Equality.Hash(Publisher));
        hash.Add(global::Hyperfluid.Equality.Hash(RunByPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(Server));
        hash.Add(global::Hyperfluid.Equality.Hash(SuggestedName));
        hash.Add(global::Hyperfluid.Equality.Hash(SuspendedByPlatform));
        hash.Add(global::Hyperfluid.Equality.Hash(TargetGeneration));
        hash.Add(global::Hyperfluid.Equality.Hash(Tools));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
