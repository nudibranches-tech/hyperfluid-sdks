// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// One of the known values below, or any other string a newer API version sends.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<KafkaOperationDto>))]
public readonly partial record struct KafkaOperationDto(string Value) : IStringEnum<KafkaOperationDto>
{
    /// <summary><c>read</c></summary>
    public static KafkaOperationDto Read { get; } = new("read");

    /// <summary><c>write</c></summary>
    public static KafkaOperationDto Write { get; } = new("write");

    /// <summary><c>create</c></summary>
    public static KafkaOperationDto Create { get; } = new("create");

    /// <summary><c>delete</c></summary>
    public static KafkaOperationDto Delete { get; } = new("delete");

    /// <summary><c>alter</c></summary>
    public static KafkaOperationDto Alter { get; } = new("alter");

    /// <summary><c>describe</c></summary>
    public static KafkaOperationDto Describe { get; } = new("describe");

    /// <summary><c>describe_configs</c></summary>
    public static KafkaOperationDto DescribeConfigs { get; } = new("describe_configs");

    /// <summary><c>alter_configs</c></summary>
    public static KafkaOperationDto AlterConfigs { get; } = new("alter_configs");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value
            is "read"
                or "write"
                or "create"
                or "delete"
                or "alter"
                or "describe"
                or "describe_configs"
                or "alter_configs";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>read</c></summary>
        public const string Read = "read";

        /// <summary><c>write</c></summary>
        public const string Write = "write";

        /// <summary><c>create</c></summary>
        public const string Create = "create";

        /// <summary><c>delete</c></summary>
        public const string Delete = "delete";

        /// <summary><c>alter</c></summary>
        public const string Alter = "alter";

        /// <summary><c>describe</c></summary>
        public const string Describe = "describe";

        /// <summary><c>describe_configs</c></summary>
        public const string DescribeConfigs = "describe_configs";

        /// <summary><c>alter_configs</c></summary>
        public const string AlterConfigs = "alter_configs";
    }

    static KafkaOperationDto IStringEnum<KafkaOperationDto>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator KafkaOperationDto(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
