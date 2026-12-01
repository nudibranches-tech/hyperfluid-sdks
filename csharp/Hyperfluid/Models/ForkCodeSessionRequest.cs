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
/// A fork carries the source's conversation and repository list, nothing
/// else: its workspace is a fresh one, each repository cloned on a new working
/// branch with the forker's own credentials, under the forker's own profile.
/// </summary>
public sealed partial record ForkCodeSessionRequest
{
    /// <summary>The <c>agent</c> property.</summary>
    [JsonPropertyName("agent")]
    public string? Agent { get; init; }

    /// <summary>
    /// Your own credential per repository name. Required for each
    /// credentialed repository of another member's session (theirs never
    /// follows the fork) unless it is on the in-cluster forge; the owner's
    /// fork keeps the source's.
    /// </summary>
    [JsonPropertyName("credentials")]
    public IReadOnlyDictionary<string, CodeSecretRefDto>? Credentials { get; init; }

    /// <summary>The <c>effort</c> property.</summary>
    [JsonPropertyName("effort")]
    public string? Effort { get; init; }

    /// <summary>The <c>model</c> property.</summary>
    [JsonPropertyName("model")]
    public string? Model { get; init; }

    /// <summary>The <c>permission_mode</c> property.</summary>
    [JsonPropertyName("permission_mode")]
    public CodePermissionModeDto? PermissionMode { get; init; }

    /// <summary>
    /// Sandbox profile name, one the caller may use; absent = the built-in
    /// Default, never the source's.
    /// </summary>
    [JsonPropertyName("profile")]
    public string? Profile { get; init; }

    /// <summary>
    /// Optional first prompt of the fork, queued until it is ready.
    /// </summary>
    [JsonPropertyName("prompt")]
    public string? Prompt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ForkCodeSessionRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Agent, other.Agent)
        && global::Hyperfluid.Equality.Equal(Credentials, other.Credentials)
        && global::Hyperfluid.Equality.Equal(Effort, other.Effort)
        && global::Hyperfluid.Equality.Equal(Model, other.Model)
        && global::Hyperfluid.Equality.Equal(PermissionMode, other.PermissionMode)
        && global::Hyperfluid.Equality.Equal(Profile, other.Profile)
        && global::Hyperfluid.Equality.Equal(Prompt, other.Prompt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Agent));
        hash.Add(global::Hyperfluid.Equality.Hash(Credentials));
        hash.Add(global::Hyperfluid.Equality.Hash(Effort));
        hash.Add(global::Hyperfluid.Equality.Hash(Model));
        hash.Add(global::Hyperfluid.Equality.Hash(PermissionMode));
        hash.Add(global::Hyperfluid.Equality.Hash(Profile));
        hash.Add(global::Hyperfluid.Equality.Hash(Prompt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
