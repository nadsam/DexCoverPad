/*
 * This file is auto-generated.  DO NOT MODIFY.
 */
package com.example.dex_touchpad;
public interface IMouseControl extends android.os.IInterface
{
  /** Default implementation for IMouseControl. */
  public static class Default implements com.example.dex_touchpad.IMouseControl
  {
    @Override public void moveCursor(float deltaX, float deltaY) throws android.os.RemoteException
    {
    }
    @Override public void sendClick(int buttonCode) throws android.os.RemoteException
    {
    }
    @Override public void sendScroll(float verticalDelta, float horizontalDelta) throws android.os.RemoteException
    {
    }
    @Override public void destroy() throws android.os.RemoteException
    {
    }
    @Override
    public android.os.IBinder asBinder() {
      return null;
    }
  }
  /** Local-side IPC implementation stub class. */
  public static abstract class Stub extends android.os.Binder implements com.example.dex_touchpad.IMouseControl
  {
    /** Construct the stub at attach it to the interface. */
    public Stub()
    {
      this.attachInterface(this, DESCRIPTOR);
    }
    /**
     * Cast an IBinder object into an com.example.dex_touchpad.IMouseControl interface,
     * generating a proxy if needed.
     */
    public static com.example.dex_touchpad.IMouseControl asInterface(android.os.IBinder obj)
    {
      if ((obj==null)) {
        return null;
      }
      android.os.IInterface iin = obj.queryLocalInterface(DESCRIPTOR);
      if (((iin!=null)&&(iin instanceof com.example.dex_touchpad.IMouseControl))) {
        return ((com.example.dex_touchpad.IMouseControl)iin);
      }
      return new com.example.dex_touchpad.IMouseControl.Stub.Proxy(obj);
    }
    @Override public android.os.IBinder asBinder()
    {
      return this;
    }
    @Override public boolean onTransact(int code, android.os.Parcel data, android.os.Parcel reply, int flags) throws android.os.RemoteException
    {
      java.lang.String descriptor = DESCRIPTOR;
      if (code >= android.os.IBinder.FIRST_CALL_TRANSACTION && code <= android.os.IBinder.LAST_CALL_TRANSACTION) {
        data.enforceInterface(descriptor);
      }
      switch (code)
      {
        case INTERFACE_TRANSACTION:
        {
          reply.writeString(descriptor);
          return true;
        }
      }
      switch (code)
      {
        case TRANSACTION_moveCursor:
        {
          float _arg0;
          _arg0 = data.readFloat();
          float _arg1;
          _arg1 = data.readFloat();
          this.moveCursor(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_sendClick:
        {
          int _arg0;
          _arg0 = data.readInt();
          this.sendClick(_arg0);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_sendScroll:
        {
          float _arg0;
          _arg0 = data.readFloat();
          float _arg1;
          _arg1 = data.readFloat();
          this.sendScroll(_arg0, _arg1);
          reply.writeNoException();
          break;
        }
        case TRANSACTION_destroy:
        {
          this.destroy();
          reply.writeNoException();
          break;
        }
        default:
        {
          return super.onTransact(code, data, reply, flags);
        }
      }
      return true;
    }
    private static class Proxy implements com.example.dex_touchpad.IMouseControl
    {
      private android.os.IBinder mRemote;
      Proxy(android.os.IBinder remote)
      {
        mRemote = remote;
      }
      @Override public android.os.IBinder asBinder()
      {
        return mRemote;
      }
      public java.lang.String getInterfaceDescriptor()
      {
        return DESCRIPTOR;
      }
      @Override public void moveCursor(float deltaX, float deltaY) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeFloat(deltaX);
          _data.writeFloat(deltaY);
          boolean _status = mRemote.transact(Stub.TRANSACTION_moveCursor, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void sendClick(int buttonCode) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeInt(buttonCode);
          boolean _status = mRemote.transact(Stub.TRANSACTION_sendClick, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void sendScroll(float verticalDelta, float horizontalDelta) throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          _data.writeFloat(verticalDelta);
          _data.writeFloat(horizontalDelta);
          boolean _status = mRemote.transact(Stub.TRANSACTION_sendScroll, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
      @Override public void destroy() throws android.os.RemoteException
      {
        android.os.Parcel _data = android.os.Parcel.obtain();
        android.os.Parcel _reply = android.os.Parcel.obtain();
        try {
          _data.writeInterfaceToken(DESCRIPTOR);
          boolean _status = mRemote.transact(Stub.TRANSACTION_destroy, _data, _reply, 0);
          _reply.readException();
        }
        finally {
          _reply.recycle();
          _data.recycle();
        }
      }
    }
    static final int TRANSACTION_moveCursor = (android.os.IBinder.FIRST_CALL_TRANSACTION + 0);
    static final int TRANSACTION_sendClick = (android.os.IBinder.FIRST_CALL_TRANSACTION + 1);
    static final int TRANSACTION_sendScroll = (android.os.IBinder.FIRST_CALL_TRANSACTION + 2);
    static final int TRANSACTION_destroy = (android.os.IBinder.FIRST_CALL_TRANSACTION + 3);
  }
  public static final java.lang.String DESCRIPTOR = "com.example.dex_touchpad.IMouseControl";
  public void moveCursor(float deltaX, float deltaY) throws android.os.RemoteException;
  public void sendClick(int buttonCode) throws android.os.RemoteException;
  public void sendScroll(float verticalDelta, float horizontalDelta) throws android.os.RemoteException;
  public void destroy() throws android.os.RemoteException;
}
