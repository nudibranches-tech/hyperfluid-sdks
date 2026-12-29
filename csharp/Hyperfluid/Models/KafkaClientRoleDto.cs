// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// The role of a Kafka client (snake_case on the wire).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaClientRoleDto>))]
public readonly partial record struct KafkaClientRoleDto(string Value) : IStringEnum<KafkaClientRoleDto>
{
    /// <summary><c>application</c></summary>
    public static KafkaClientRoleDto Application { get; } = new("application");

    /// <summary><c>console</c></summary>
    public static KafkaClientRoleDto Console { get; } = new("console");

    /// <summary><c>ops</c></summary>
    public static KafkaClientRoleDto Ops { get; } = new("ops");

    /// <summary><c>registry</c></summary>
    public static KafkaClientRoleDto Registry { get; } = new("registry");

    /// <summary><c>connect</c></summary>
    public static KafkaClientRoleDto Connect { get; } = new("connect");

    /// <summary><c>mirror</c></summary>
    public static KafkaClientRoleDto Mirror { get; } = new("mirror");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "application" or "console" or "ops" or "registry" or "connect" or "mirror";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>application</c></summary>
        public const string Application = "application";

        /// <summary><c>console</c></summary>
        public const string Console = "console";

        /// <summary><c>ops</c></summary>
        public const string Ops = "ops";

        /// <summary><c>registry</c></summary>
        public const string Registry = "registry";

        /// <summary><c>connect</c></summary>
        public const string Connect = "connect";

        /// <summary><c>mirror</c></summary>
        public const string Mirror = "mirror";
    }

    static KafkaClientRoleDto IStringEnum<KafkaClientRoleDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaClientRoleDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
