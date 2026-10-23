// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How the replicas of a <c>ContainerApp</c> reach one persistent volume.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<PersistenceAccess>))]
public readonly partial record struct PersistenceAccess(string Value) : IStringEnum<PersistenceAccess>
{
    /// <summary><c>exclusive</c></summary>
    public static PersistenceAccess Exclusive { get; } = new("exclusive");

    /// <summary><c>shared</c></summary>
    public static PersistenceAccess Shared { get; } = new("shared");

    /// <summary><c>perReplica</c></summary>
    public static PersistenceAccess PerReplica { get; } = new("perReplica");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "exclusive" or "shared" or "perReplica";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>exclusive</c></summary>
        public const string Exclusive = "exclusive";

        /// <summary><c>shared</c></summary>
        public const string Shared = "shared";

        /// <summary><c>perReplica</c></summary>
        public const string PerReplica = "perReplica";
    }

    static PersistenceAccess IStringEnum<PersistenceAccess>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator PersistenceAccess(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
