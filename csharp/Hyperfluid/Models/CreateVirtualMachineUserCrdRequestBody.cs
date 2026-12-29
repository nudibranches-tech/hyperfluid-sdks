// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateVirtualMachineUserCrdRequestBody</c> object.</summary>
public sealed partial record CreateVirtualMachineUserCrdRequestBody
{
    /// <summary>
    /// Generate a password for the account and store it in the secret manager.
    /// </summary>
    [JsonPropertyName("generate_password")]
    public bool? GeneratePassword { get; init; }

    /// <summary>
    /// Name of a plaintext secret holding the SSH public key to authorize on
    /// the account.
    /// </summary>
    [JsonPropertyName("ssh_public_key_secret_name")]
    public string? SshPublicKeySecretName { get; init; }

    /// <summary>
    /// User-defined tags, under the platform tag rule.
    /// </summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<string>? Tags { get; init; }

    /// <summary>
    /// Guest OS account name. Lowercase letters, digits, hyphens, underscores.
    /// </summary>
    [JsonPropertyName("username")]
    public required string Username { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateVirtualMachineUserCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(GeneratePassword, other.GeneratePassword)
        && global::Hyperfluid.Equality.Equal(SshPublicKeySecretName, other.SshPublicKeySecretName)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(Username, other.Username)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(GeneratePassword));
        hash.Add(global::Hyperfluid.Equality.Hash(SshPublicKeySecretName));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(Username));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
