// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What happened to an egress list.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<EgressListAction>))]
public readonly partial record struct EgressListAction(string Value) : IStringEnum<EgressListAction>
{
    /// <summary><c>created</c></summary>
    public static EgressListAction Created { get; } = new("created");

    /// <summary><c>updated</c></summary>
    public static EgressListAction Updated { get; } = new("updated");

    /// <summary><c>deleted</c></summary>
    public static EgressListAction Deleted { get; } = new("deleted");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "created" or "updated" or "deleted";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>created</c></summary>
        public const string Created = "created";

        /// <summary><c>updated</c></summary>
        public const string Updated = "updated";

        /// <summary><c>deleted</c></summary>
        public const string Deleted = "deleted";
    }

    static EgressListAction IStringEnum<EgressListAction>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator EgressListAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
