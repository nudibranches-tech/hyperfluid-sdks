// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UpdateInboundEmailSourceConfigImapVariant</c> object.</summary>
public sealed partial record UpdateInboundEmailSourceConfigImapVariant
{
    /// <summary>The <c>ca_cert</c> property.</summary>
    [JsonPropertyName("ca_cert")]
    public string? CaCert { get; init; }

    /// <summary>The <c>catch_all</c> property.</summary>
    [JsonPropertyName("catch_all")]
    public bool? CatchAll { get; init; }

    /// <summary>The <c>folder</c> property.</summary>
    [JsonPropertyName("folder")]
    public required string Folder { get; init; }

    /// <summary>The <c>host</c> property.</summary>
    [JsonPropertyName("host")]
    public required string Host { get; init; }

    /// <summary>
    /// A new password, as a literal. Omit both password fields to keep the
    /// current one.
    /// </summary>
    [JsonPropertyName("password")]
    public string? Password { get; init; }

    /// <summary>The <c>password_secret</c> property.</summary>
    [JsonPropertyName("password_secret")]
    public SecretRef? PasswordSecret { get; init; }

    /// <summary>The <c>port</c> property.</summary>
    [JsonPropertyName("port")]
    public required int Port { get; init; }

    /// <summary>The <c>use_tls</c> property.</summary>
    [JsonPropertyName("use_tls")]
    public bool? UseTls { get; init; }

    /// <summary>The <c>username</c> property.</summary>
    [JsonPropertyName("username")]
    public required string Username { get; init; }

    /// <summary>The <c>transport</c> property.</summary>
    [JsonPropertyName("transport")]
    public string Transport { get; init; } = "imap";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateInboundEmailSourceConfigImapVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(CaCert, other.CaCert)
        && global::Hyperfluid.Equality.Equal(CatchAll, other.CatchAll)
        && global::Hyperfluid.Equality.Equal(Folder, other.Folder)
        && global::Hyperfluid.Equality.Equal(Host, other.Host)
        && global::Hyperfluid.Equality.Equal(Password, other.Password)
        && global::Hyperfluid.Equality.Equal(PasswordSecret, other.PasswordSecret)
        && global::Hyperfluid.Equality.Equal(Port, other.Port)
        && global::Hyperfluid.Equality.Equal(UseTls, other.UseTls)
        && global::Hyperfluid.Equality.Equal(Username, other.Username)
        && global::Hyperfluid.Equality.Equal(Transport, other.Transport)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(CaCert));
        hash.Add(global::Hyperfluid.Equality.Hash(CatchAll));
        hash.Add(global::Hyperfluid.Equality.Hash(Folder));
        hash.Add(global::Hyperfluid.Equality.Hash(Host));
        hash.Add(global::Hyperfluid.Equality.Hash(Password));
        hash.Add(global::Hyperfluid.Equality.Hash(PasswordSecret));
        hash.Add(global::Hyperfluid.Equality.Hash(Port));
        hash.Add(global::Hyperfluid.Equality.Hash(UseTls));
        hash.Add(global::Hyperfluid.Equality.Hash(Username));
        hash.Add(global::Hyperfluid.Equality.Hash(Transport));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
